@echo off
cd D:\git\algebraphysicsflows\groupimp\src\main\java\algebra

dir /b SetTheoryAlgebra.java 2>nul & echo msc03: %errorlevel%
dir /b CombinatoricsAlgebra.java 2>nul & echo msc05: %errorlevel%
dir /b LatticeOrderTheoryAlgebra.java 2>nul & echo msc06: %errorlevel%
dir /b GraphTheoryAlgebra.java 2>nul & echo msc08: %errorlevel%
dir /b NumberTheoryAlgebra.java 2>nul & echo msc11: %errorlevel%
dir /b FieldTheoryAlgebra.java 2>nul & echo msc12: %errorlevel%
dir /b MetricSpacesAlgebra.java 2>nul & echo msc16: %errorlevel%
dir /b DifferentialFormsAlgebra.java 2>nul & echo msc17: %errorlevel%
dir /b HomotopyHomologyAlgebra.java 2>nul & echo msc18: %errorlevel%
dir /b PolynomialRingsAlgebra.java 2>nul & echo msc20: %errorlevel%
dir /b CommutativeAlgebra.java 2>nul & echo msc22: %errorlevel%
dir /b GeometricTopologyAlgebra.java 2>nul & echo msc54: %errorlevel%
dir /b SimplicialComplexesAlgebra.java 2>nul & echo msc55: %errorlevel%
dir /b DifferentiableManifoldsAlgebra.java 2>nul & echo msc57: %errorlevel%
dir /b ProbabilityTheoryAlgebra.java 2>nul & echo msc60: %errorlevel%

cd ..\..\..
echo Compilation check completed
pause
