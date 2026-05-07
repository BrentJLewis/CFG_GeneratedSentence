Context-Free Grammar Sentence Generator
Overview

This project was created to demonstrate the use of Context-Free Grammars (CFGs) in Python by generating random sentences using recursive grammar expansion. The program builds grammatically structured sentences from a predefined set of grammar production rules and displays each step of the derivation process.

The project showcases concepts commonly used in:

Formal languages
Computational linguistics
Natural language processing
Recursive algorithms
Syntax generation
Technologies Used
Python
Recursion
Randomization
Context-Free Grammar Rules
Features
Context-Free Grammar Implementation

The program uses a CFG consisting of:

Sentence structures
Noun phrases
Articles
Nouns
Adjectives
Verbs
Recursive Sentence Generation
Expands grammar symbols recursively
Randomly selects production rules
Builds unique sentences each time the program runs
Step-by-Step Derivation Output

The program prints the grammar expansion process for each generated sentence, allowing users to see how the final sentence is constructed from the starting symbol.

Random Sentence Creation

Each generated sentence varies due to randomized grammar rule selection.

Grammar Structure
Symbol	Description
S	Sentence
NP	Noun Phrase
Art	Article
N	Noun
Adj	Adjective
V	Verb
Example Grammar Rules
Sentence Rule
S → NP V NP
Noun Phrase Rules
NP → Art N
NP → Art Adj N
Vocabulary Categories
Articles: the, a
Nouns: dog, cat, bird, frog, bear
Adjectives: fast, big, small, slow, smart
Verbs: smells, chases, avoids, sees, fights
How It Works
The program begins with the starting symbol S
A random production rule is selected
Non-terminal symbols are recursively expanded
Terminal words are combined into a complete sentence
The derivation steps are displayed during generation
Running the Program
Run
python grammar_generator.py

The program will prompt the user to enter the number of sentences to generate.

Educational Purpose

This project was designed to demonstrate:

Context-Free Grammar construction
Recursive function design
Randomized sentence generation
Parse tree style derivations
Basic natural language generation concepts
Output

The program outputs:

Grammar expansion steps
Randomly generated sentences
Recursive derivation structure

Each execution produces different sentences due to random grammar rule selection.

Disclaimer

This project was created for educational and academic purposes to demonstrate formal grammar systems and recursive sentence generation in Python.