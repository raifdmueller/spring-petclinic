outputPath = 'build/docs'
inputPath = 'docs'

inputFiles = [
    [file: 'socratic/QUESTION_TREE.adoc',   formats: ['html', 'pdf']],
    [file: 'socratic/OPEN_QUESTIONS.adoc',  formats: ['html', 'pdf']],
]

taskInputsDirs = ["${inputPath}"]
taskInputsFiles = []

confluence = [:]
