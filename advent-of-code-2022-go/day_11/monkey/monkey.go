package monkey

import (
	"regexp"
	"strconv"
	"strings"
)

type Monkey struct {
	startingItems []int
	operation     string
	test          string
}

var monkeys []Monkey

func ParseInput(inputString string) {
	input := splitByEmptyNewline(inputString)
	monkeys = make([]Monkey, len(input))

	for i, monkeyInput := range input {
		monkeyInputLines := strings.Split(monkeyInput, "\n")

		var startingItems []int = convertToIntArray(strings.Split(strings.ReplaceAll(monkeyInputLines[1], "Starting items: ", ""), ", "))
		var operation = strings.ReplaceAll(monkeyInputLines[1], "Operation: ", "")
	}
}

func convertToIntArray(input []string) []int {
	var output = []int{}

	for _, i := range input {
		j, err := strconv.Atoi(strings.ReplaceAll(i, " ", ""))
		if err != nil {
			panic(err)
		}
		output = append(output, j)
	}
	return output
}
func splitByEmptyNewline(str string) []string {
	strNormalized := regexp.
		MustCompile("\r\n").
		ReplaceAllString(str, "\n")

	return regexp.
		MustCompile(`\n\s*\n`).
		Split(strNormalized, -1)
}
