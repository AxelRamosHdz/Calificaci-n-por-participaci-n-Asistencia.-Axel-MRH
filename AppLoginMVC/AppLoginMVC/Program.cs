using AppLoginMVC.Modelo;
using AppLoginMVC.Vista;
namespace AppLoginMVC
{
    internal static class Program
    {
        /// <summary>
        ///  The main entry point for the application.
        /// </summary>
        [STAThread]
        static void Main()
        {
            // To customize application configuration such as set high DPI settings or default font,
            // see https://aka.ms/applicationconfiguration.
            ApplicationConfiguration.Initialize();
            // Verificar conexión a MySQL antes de iniciar
            if (!ConexionDB.ProbarConexion())
            {
                MessageBox.Show(
                "No se pudo conectar a la base de datos MySQL.\n" +
               "Verifica que MySQL esté activo y que los datos\n" +
               "de conexión en ConexionDB.cs sean correctos.",
               "Error de conexión",
               MessageBoxButtons.OK,
               MessageBoxIcon.Error);
                return; // Salir si no hay conexión
            }

            Application.Run(new FrmLogin());
        }
    }
}