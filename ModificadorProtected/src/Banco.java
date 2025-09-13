public class Banco {
    protected int saldo; //al hacer eso, cualquier clase del mismo paquete puede acceder directamente a este atributo y rompe la seguridad
    //lo ideal seria hacerlo en vez de protected, poner private para que asi pueda usarse solo dentro de la misma clase
    //para la que fue declarado

}
