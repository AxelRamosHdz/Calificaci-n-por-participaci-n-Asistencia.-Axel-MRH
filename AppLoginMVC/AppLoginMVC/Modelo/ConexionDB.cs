using System;
using System.Collections.Generic;
using System.Text;
using MySql.Data.MySqlClient;
public class ConexionDB
{
    // ── Parámetros de conexión — ajusta según tu entorno ──────
    private static readonly string CadenaConexion =
     "server=localhost;port=3306;database=app_login_csharp;uid=root;pwd=Axel2006.;";
    // Instancia única (Singleton)
    private static ConexionDB? _instancia;
    private MySqlConnection? _conexion;
    private ConexionDB() { }
    public static ConexionDB Instancia
    {
        get
        {
            _instancia ??= new ConexionDB();
            return _instancia;
        }
    }
    // Obtener (o abrir) la conexión
    public MySqlConnection GetConexion()
    {
        try
        {
            if (_conexion == null)
                _conexion = new MySqlConnection(CadenaConexion);
            if (_conexion.State != System.Data.ConnectionState.Open)
                _conexion.Open();
        }
        catch (MySqlException ex)
        {
            MessageBox.Show(ex.ToString());
        }
        catch (Exception ex)
        {
            MessageBox.Show(ex.ToString());
        }
        return _conexion;
    }
    // Cerrar conexión de forma segura
    public void Cerrar()
    {
        if (_conexion?.State == System.Data.ConnectionState.Open)
            _conexion.Close();
    }
    // Probar conexión (útil en el inicio de la app)
    public static bool ProbarConexion()
    {
        try
        {
            using var conn = new MySqlConnection(CadenaConexion);
            conn.Open();
            return true;
        }
        catch { return false; }
    }
}

    
