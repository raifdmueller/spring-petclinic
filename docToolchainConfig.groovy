outputPath = 'build/docs'
inputPath = 'docs'

inputFiles = [
    // Phase 1: Socratic Code-Theory Recovery
    [file: 'socratic/QUESTION_TREE.adoc',          formats: ['html', 'pdf']],
    [file: 'socratic/OPEN_QUESTIONS.adoc',         formats: ['html', 'pdf']],
    [file: 'socratic/README.adoc',                 formats: ['html']],

    // Phase 2: PRD
    [file: 'prd/prd.adoc',                         formats: ['html', 'pdf']],

    // Phase 2: Specifications
    [file: 'specs/use-cases.adoc',                 formats: ['html', 'pdf']],
    [file: 'specs/data-model.adoc',                formats: ['html', 'pdf']],
    [file: 'specs/acceptance-criteria.adoc',       formats: ['html', 'pdf']],
    [file: 'specs/test-traceability.adoc',         formats: ['html']],

    // Phase 2: arc42 architecture documentation
    [file: 'arc42/arc42.adoc',                     formats: ['html', 'pdf']],

    // Phase 2: Architecture Decision Records
    [file: 'adrs/index.adoc',                      formats: ['html']],
    [file: 'adrs/adr-001-spring-data-jpa.adoc',    formats: ['html']],
    [file: 'adrs/adr-002-thymeleaf.adoc',          formats: ['html']],
    [file: 'adrs/adr-003-eager-fetching.adoc',     formats: ['html']],
    [file: 'adrs/adr-004-cache-vets-only.adoc',    formats: ['html']],
    [file: 'adrs/adr-005-handwritten-schema.adoc', formats: ['html']],
    [file: 'adrs/adr-006-no-spring-security.adoc', formats: ['html']],
    [file: 'adrs/adr-007-maven-and-gradle.adoc',   formats: ['html']],
]

taskInputsDirs = ["${inputPath}"]
taskInputsFiles = []

confluence = [:]
