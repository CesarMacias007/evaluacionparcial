/*   */ package contable;
/*   */ public class Facturacion {
/*   */   public static double calcular(double subtotal, double descuento) {
            double base = subtotal - descuento;
/* 4 */     return base + base * 0.15D;
/*   */   }
/*   */ }


/* Location:              C:\Users\klaus\OneDrive\Documents\archivo2026122915556\Evaluación parcial\SistemaGestionContable.jar!\contable\Facturacion.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */