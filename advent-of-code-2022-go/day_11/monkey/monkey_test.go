package monkey

import (
	"testing"

	"github.com/Yalz/adventofcode/common"
)

func TestParseInput(t *testing.T) {
	tests := []struct {
		name  string
		input string
	}{
		{"abc", common.ReadFile("/../data/example.txt")},
	}
	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			ParseInput(tt.input)
		})
	}
}
