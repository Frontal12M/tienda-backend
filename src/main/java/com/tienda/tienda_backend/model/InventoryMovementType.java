package com.tienda.tienda_backend.model;
/*
 * PURCHASE   -> entrada por compra de mercancía
SALE       -> salida por venta
ADJUSTMENT -> ajuste manual de inventario
RETURN     -> devolución
 */
public enum InventoryMovementType {
    PURCHASE,
    SALE,
    ADJUSTMENT,
    RETURN
}