package main

func power(base int, exponent int) int {
	if exponent == 0 {
		return 1
	}
	return base * power(base, exponent-1)
}
