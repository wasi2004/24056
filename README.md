# Random Generator Project

This project implements a novel random number generator using multiple 
static overloaded methods (int, double, float, mixed).

## Mathematical Basis

Derived from:
    f(|x|,|n|) = { x * (n/x - 1) <= n , x , x<<n , n ∈ Z }

We compute:
    f = x * (n/x − 1)
If f is too large:
    f = x << 1
Final random value:
    result = |f % n|

## Usage Example
NovelRandomGenerator.generate(7, 100);
NovelRandomGenerator.generate(12.7, 500.5);
NovelRandomGenerator.generate(3.5f, 20.5f);
NovelRandomGenerator.generate(8, 999.3);

## File Structure
RandomGeneratorProject/
 ├── NovelRandomGenerator.java
 ├── MainClass.java
 └── README.md
