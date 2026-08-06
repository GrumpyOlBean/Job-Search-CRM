#TODO
##Issues
###Issue - Bean Validation
Company PUT endpoint lacks Bean Validation (intentional, temporary)

updateCompany in CompanyController does not have @Valid on its @RequestBody Company company parameter, unlike createCompany.

Why: updateCompany implements partial updates (only non-null fields in the request are applied — see CompanyService.updateCompany). Bean Validation annotations like @NotBlank on the Company entity validate the entire object as submitted, so applying @Valid here would incorrectly reject legitimate partial updates (e.g. PUT with only {"industry": "Fintech"} would fail because name is null in the request, even though the client never intended to change it).

Current risk: A client can PUT a name of "" (empty string) or "   " (whitespace) since these are non-null and bypass the manual null-checks in the service. This will eventually hit the DB's @Column(nullable = false) constraint on name and throw a raw DataIntegrityViolationException, which GlobalExceptionHandler does not currently catch — resulting in an unhandled 500 instead of a clean 400/409.

Fix (planned): Split Company into separate request DTOs — e.g. CompanyCreateRequest (all fields required, fully validated) and CompanyUpdateRequest (all fields optional, only non-null ones applied) — instead of reusing the entity itself as the request body for both create and update. Revisit once DTOs are introduced (see roadmap: "Entity vs DTO").

Workaround until fixed: none currently — same-layer null checks in CompanyService.updateCompany do not catch empty/whitespace strings.


