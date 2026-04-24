# Quantum Car — OOP Design Challenge
Fawry N² Internship Program

## Overview
A car factory system designed using Object-Oriented Programming principles in Java.

## Design Decisions
- **Engine** is an abstract class — all engines share increase() and decrease() behavior
- **GasolineEngine and ElectricEngine** extend Engine with their own setSpeed implementation
- **MixedHybridEngine** uses composition — contains both engines internally and switches between them based on speed (below 50 km/h → Electric, 50+ → Gas)
- **Car** delegates speed management to the installed engine via setSpeed()
- **CarFactory** creates and replaces engines using the Factory pattern

## Classes
- `Engine` — abstract base class
- `GasolineEngine` — gas engine implementation
- `ElectricEngine` — electric engine implementation  
- `MixedHybridEngine` — hybrid engine with cost-optimized switching
- `Car` — vehicle with start, stop, accelerate, brake operations
- `CarFactory` — creates cars and replaces engines

