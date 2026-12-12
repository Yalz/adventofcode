package common

import (
	"io/ioutil"
	"log"
	"os"
)

func ReadFile(path string) string {
	pwd, _ := os.Getwd()

	fileContent, err := ioutil.ReadFile(pwd + path)
	if err != nil {
		log.Fatal(err)
	}

	// Convert []byte to string
	text := string(fileContent)

	return text
}
