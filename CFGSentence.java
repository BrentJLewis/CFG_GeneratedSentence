import random

# Context-Free Grammar (CFG) with  nouns, verbs, and adjectives
grammar = {
    "S": [["NP", "V", "NP"]],
    "NP": [["Art", "N"], ["Art", "Adj", "N"]],
    "Art": [["the"], ["a"]],
    "N": [["dog"], ["cat"], ["bird"], ["frog"], ["bear"]],
    "Adj": [["fast"], ["big"], ["small"], ["slow"], ["smart"]],
    "V": [["smells"], ["chases"], ["avoids"], ["sees"], ["fights"]]
}

# Function to generate sentence with steps
def SentenceSteps(symbol, level = 0):
    indent = "  " * level  # Indent for cleaner output

    # return if terminal symbol
    if symbol not in grammar:
        return symbol
    
    # Choose a random option for this non-terminal
    option = random.choice(grammar[symbol])
    
    print(indent, symbol, "->", option)  # Show step
    
    words = []
    for part in option:
        words.append(SentenceSteps(part, level + 1))
    
        sentence = ""
    for w in words:
        sentence += w + " "
    return sentence

# Generate multiple sentences with steps
def GenerateSentences(num):
    for i in range(num):
        print(f"\nSentence {i+1}:")
        sentence = SentenceSteps("S")
        print(f"Generated sentence: {sentence}")

# Ask user for number of sentences
num_sentences = int(input("How many sentences would you like to generate? "))
GenerateSentences(num_sentences)