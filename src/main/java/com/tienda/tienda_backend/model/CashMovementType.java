package com.tienda.tienda_backend.model;
/*
OPENING    -> apertura de caja
SALE       -> venta
EXPENSE    -> gasto
WITHDRAWAL -> retiro de dinero
INCOME     -> ingreso manual
CLOSING    -> cierre de caja
*/
public enum CashMovementType {
    OPENING,
    SALE,
    EXPENSE,
    WITHDRAWAL,
    INCOME,
    CLOSING
}