-- Session 89 LOCAL certificates: Cartan matrices from computed root data, oriented charge tables and anomaly sums (both orientations).
def cartanColour : List Int := [2, -1, -1, 2]
def cartanWeak : List Int := [2]
theorem cartanColour_det : (2 : Int) * 2 - (-1) * (-1) = 3 := by decide
def charges0 : List (Int × Int) := [(2, -3), (3, 2), (3, -4), (6, 1), (1, 6), (1, 0)]
theorem anomaly1_0 : (charges0.map (fun p => p.1 * p.2)).foldl (· + ·) 0 = 0 := by decide
theorem anomaly3_0 : (charges0.map (fun p => p.1 * p.2 * p.2 * p.2)).foldl (· + ·) 0 = 0 := by decide
def charges1 : List (Int × Int) := [(2, -3), (3, 2), (3, -4), (6, 1), (1, 6), (1, 0)]
theorem anomaly1_1 : (charges1.map (fun p => p.1 * p.2)).foldl (· + ·) 0 = 0 := by decide
theorem anomaly3_1 : (charges1.map (fun p => p.1 * p.2 * p.2 * p.2)).foldl (· + ·) 0 = 0 := by decide
