package no.uib.inf101.sem2.grid;
//Author inf101 teamet
/** A collection of the position of a cell with a given value */
public record GridCell<E>(CellPosition pos, E value) {}
