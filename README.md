# VehicleManagement

Jeff’s Car Rental – Cost Summary Module
Assumptions, Architecture & Setup Guide
1. Setup & How to Run
This project uses Java 17 and Maven. You can run it from the terminal or from Eclipse.
1.1 Requirements
•	Java 17 installed 
•	Maven installed 
1.2 Using Command Prompt
Run tests:
mvn clean test
Build:
mvn clean package
1.3 Using Eclipse
1.	Right-click project → Properties → Java Build Path → JRE System Library → Execution Environment → JavaSE-17 
2.	Right-click project → Run As → Maven Build → Goals: clean test 
3.	Right-click project → Run As → Maven Build → Goals: clean package 
________________________________________
2. Scope, Validation & Assumptions
2.1 Scope & Purpose
This module computes a receipt-like cost breakdown per vehicle (distance, energy/fuel, add-on fees, eco-bonus) and a grand total across vehicles for a given day. No GUI or persistence is included—just core calculations and console printing.
2.2 Input & Validation (enforced by Strategy components)
•	Distance must be > 0 for base/eco calculations (throws IllegalArgumentException if ≤ 0). 
•	Energy used ≥ 0 (negative throws). 
•	City km ≥ 0 (negative throws). 
•	Tunnel passages ≥ 0 (negative treated as invalid). 
2.3 Money, Scale & Rounding
•	All currency values use BigDecimal. 
•	Scale: 2 decimal places (currency format). 
•	Rounding: RoundingMode.HALF_UP. 
•	All component amounts return values already scaled to 2 decimals. 
•	Subtotals/totals are also scaled with HALF_UP. 
________________________________________
3. Architecture Summary
3.1 Design Patterns
•	Strategy Pattern: Each pricing rule is implemented as a CostComponent (e.g., BaseDistance, Energy, Motorway Vignette, Gubrist Tunnel, City Congestion, Eco-bonus). The calculator aggregates components and sums their amounts. 
•	Builder Pattern: CostBreakdown uses a fluent builder to construct the receipt data (avoids long constructors, makes line items explicit). 
3.2 Separation of Concerns
•	Calculation: Strategy components + RentalCalculator aggregator. 
•	Data/DTOs: RentalTrip (Builder), CostBreakdown. 
•	Presentation: ReceiptPrinter (console output via System.out.println). 
________________________________________
4. Receipt Output Conventions
•	Printed to console using System.out.println (simple, receipt-like format). 
•	Always prints: Vehicle type, Distance Cost, Energy Cost, Subtotal. 
•	Prints Motorway Vignette, Tunnel Cost, City Fee only when > 0. 
•	Prints Eco Bonus only when negative (applied).

