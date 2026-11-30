# AI Usage — AzPay Bank Login Testing

## 1. Məqsəd və istifadə olunan alət

**AI aləti:** ChatGPT (OpenAI)  
**Test obyekti:** Fiktiv AzPay Bank mobil tətbiqinin giriş funksionallığı  
**Məqsəd:** Süni intellekt vasitəsilə tələblərin analizi, risklərin müəyyənləşdirilməsi və ən dəyərli 15 test case-in hazırlanması.

AI test dizaynına dəstək vasitəsi kimi istifadə edildi. Tələblər istifadəçi tərəfindən təqdim edildi; testlərin faktiki icrası və nəticələrin biznes komandası tərəfindən təsdiqi aparılmadı.

## 2. AI ilə iş prosesi və dialoq

Aşağıda dialoqun məzmunu Markdown formatında saxlanılır. Uzun prompt-lar və cavablar strukturlaşdırılmış şəkildə təqdim edilir; bu, sözbəsöz chat ixracı deyil.

### Mərhələ 1 — İlkin prompt-un hazırlanması

**İstifadəçi:** Login funksiyası üçün AI-a test case-lər yazdıracam. Mənə hər hansı AI alətinə effektiv test case-lər yazdıra biləcəyim prompt hazırla.

**AI cavabı:** Senior QA Engineer roluna əsaslanan ingilisdilli prompt təklif edildi. Prompt aşağıdakı istiqamətləri əhatə edirdi:

- Positive və Negative Testing: düzgün və yanlış məlumatlar, boş sahələr, qeydiyyatsız və bloklanmış hesablar.
- Input Validation və Boundary Testing: minimum/maksimum uzunluq, boşluqlar, xüsusi simvollar, Unicode, email formatı və injection yoxlamaları.
- UI/UX: password masking, Show/Hide Password, Remember Me, Forgot Password, klaviatura və accessibility.
- Security: brute-force, rate limiting, session management, secure cookies, CSRF, authentication bypass, user enumeration və HTTPS.
- Session və Compatibility: refresh, logout, qorunan səhifələr, paralel sessiyalar, müxtəlif brauzerlər, şəbəkə xətaları və təkrar kliklər.
- EP, BVA, Decision Table, State Transition, Error Guessing və Risk-Based Testing texnikaları.
- Unikal ID, başlıq, preconditions, test data, addımlar, expected result, prioritet, risk və automation candidate sütunları.

İlkin prompt ən azı 40 mənalı test case, çatışmayan tələblərin siyahısı və coverage summary tələb edirdi. AI əlavə olaraq Requirement Analysis → Scenario Generation → Test Case Generation → Quality Review → Automation Assessment ardıcıllığını tövsiyə etdi.

### Mərhələ 2 — Prompt-un universallaşdırılması

**İstifadəçi:** Tələbləri özüm ayrıca əlavə edəcəm, promptu buna uyğun hazırla.

**AI cavabı:** Konkret login elementləri və biznes qaydaları prompt-dan çıxarıldı. Tələblər əsas məlumat mənbəyi kimi müəyyən edildi. Minimum test sayı ləğv edildi, çünki bu, təkrarlanan testlərə səbəb ola bilər. Requirement-Based və Additional Risk-Based testlər ayrıldı, RTM və keyfiyyət yoxlaması əlavə edildi. Nəticə üçün ingilis dili və standart cədvəl formatı seçildi.


### Mərhələ 4 — Yekun prompt və tələblər

İstifadəçi yekun prompt-u aşağıdakı məzmunla təqdim etdi:

```text
# Role
Act as an experienced Senior QA Engineer with strong expertise in software testing, ISTQB standards, test design techniques, risk analysis, and requirement analysis.

# Objective
Generate comprehensive, accurate, and executable 15 test cases in Azerbaijan language based on the requirements, acceptance criteria, business rules, and design materials provided below.

# Input
Feature Description, Functional Requirements, Acceptance Criteria, Business Rules, UI/UX Design, Technical Documentation, Additional Information.
Use the provided information as the primary source of truth.

# Requirement Analysis
Analyze requirements and acceptance criteria; identify functional and non-functional requirements, business rules, dependencies, constraints, validation rules, ambiguity, missing or contradictory requirements, risks, alternative flows and exceptional situations. Consider frontend and backend behavior where applicable. Do not invent business rules. Ask clarification questions and explicitly mark assumptions.

# Test Coverage
Cover relevant positive, negative, functional, boundary, input validation, business logic, UI/UX, security, accessibility, integration, compatibility, error handling, permission and authorization, state transition and edge cases. Do not force irrelevant categories. Separate requirement-based and additional risk-based or exploratory tests.

# Test Design Techniques
Apply Equivalence Partitioning, Boundary Value Analysis, Decision Table Testing, State Transition Testing, Error Guessing and Use Case Testing where appropriate. Prioritize by business impact and likelihood of failure.

# Test Case Quality Standards
Use unique IDs, descriptive titles, specific objectives, preconditions, relevant test data, executable steps, measurable expected results, independent tests and requirement traceability. Avoid duplication, unnecessary steps, unrelated validations, vague expected results and unsupported assumptions. Prioritize quality over quantity.

# Output Format
Test Case ID | Requirement Reference | Test Case Title | Test Type | Priority | Preconditions | Test Data | Test Steps | Expected Result
Assign reference IDs if missing. If expected behavior is undefined, mark it as "TBD – Requirement Clarification Needed".

# Requirement Traceability
Provide an RTM with requirement reference, summary, related test IDs and coverage status (Covered / Partially Covered / Not Covered / Not Testable).

# Quality Review
Check coverage, missing scenarios, duplication, test data, expected results, executable steps, priorities and edge cases.

# Final Output Structure
1. Requirement Analysis
2. Identified Risks
3. Clarification Questions
4. Assumptions
5. Requirement-Based Test Cases
6. Additional Risk-Based Test Cases
7. Requirement Traceability Matrix
8. Test Coverage Summary
Proceed with supported tests despite individual missing requirements.
Generate the output in English using professional QA terminology.
```

**Dil qeydi:** Yekun prompt-un məqsəd hissəsində Azərbaycan dili, son hissəsində isə ingilis dili tələb olunurdu. AI test case-ləri Azərbaycan dilində, QA terminlərini isə əsasən ingilis dilində təqdim etdi.

### Təqdim edilmiş orijinal tələblər

Fiktiv "AzPay Bank" mobil tətbiqinin giriş ekranı üçün tələblər aşağıdadır. Tələblər qəsdən tam deyil.

1. **LR-01.** İstifadəçi telefon nömrəsi və şifrə ilə daxil olur.
2. **LR-02.** Telefon nömrəsi +994 ilə başlayır, ardınca 9 rəqəm gəlir (məs. +994501234567).
3. **LR-03.** Şifrə 8–16 simvoldan ibarətdir. İçində ən azı bir böyük hərf və bir rəqəm olmalıdır.
4. **LR-04.** Ardıcıl 3 səhv şifrədən sonra hesab 15 dəqiqəlik bloklanır.
5. **LR-05.** Düzgün şifrədən sonra telefona 4 rəqəmli SMS kodu göndərilir. Kod 60 saniyə etibarlıdır.
6. **LR-06.** Uğurlu girişdən sonra istifadəçi ana səhifəyə yönləndirilir və hesablarının balansını görür.

## 3. AI tərəfindən təqdim edilmiş yekun cavab

### 3.1. Requirement Analysis

| Tələb | Funksionallıq | Yoxlanılacaq davranış | Texnika |
|---|---|---|---|
| LR-01 | Autentifikasiya | Telefon və şifrə ilə giriş | EP |
| LR-02 | Telefon validasiyası | Prefiks, uzunluq, simvollar | EP, BVA |
| LR-03 | Şifrə validasiyası | Uzunluq, böyük hərf, rəqəm | EP, BVA, Decision Table |
| LR-04 | Bloklanma | Ardıcıl səhv cəhdlər və müddət | State Transition, BVA |
| LR-05 | SMS | Göndərilmə, format, etibarlılıq | EP, BVA, State Transition |
| LR-06 | Uğurlu giriş | Ana səhifə və balanslar | Use Case Testing |

### 3.2. Identified Risks

| Risk | Təsvir | Səviyyə |
|---|---|---|
| R-01 | Yanlış məlumatlarla autentifikasiya | Kritik |
| R-02 | SMS təsdiqlənmədən bank hesablarına giriş | Kritik |
| R-03 | Başqa istifadəçinin balansının göstərilməsi | Kritik |
| R-04 | Üç uğursuz cəhddən sonra bloklanmama | Yüksək |
| R-05 | Bloklanmış hesaba düzgün şifrə ilə giriş | Yüksək |
| R-06 | Vaxtı bitmiş SMS kodunun qəbul edilməsi | Yüksək |
| R-07 | SMS kodunun təkrar istifadəsi | Yüksək |
| R-08 | Telefon və şifrə validasiyasının düzgün aparılmaması | Orta |

### 3.3. Clarification Questions

1. Boş telefon və şifrə sahələri üçün hansı xəta mesajı göstərilməlidir?
2. Qeydiyyatsız telefon nömrəsi daxil ediləndə sistem necə davranmalıdır?
3. Şifrədə xüsusi simvollara və boşluqlara icazə verilirmi?
4. Formatı yanlış şifrə uğursuz cəhd hesab edilirmi?
5. İki səhv şifrədən sonra düzgün şifrə daxil edilərsə sayğac sıfırlanırmı?
6. Bloklanma müddətində yeni cəhd müddəti yeniləyirmi?
7. Yanlış SMS kodu üçün neçə cəhd mümkündür?
8. SMS müddəti generasiya, göndərilmə, yoxsa qəbul anından hesablanır?
9. Tam 60-cı saniyədə kod etibarlıdırmı?
10. Yeni SMS kodu əvvəlkini etibarsız edirmi?
11. İstifadə edilmiş kod təkrar istifadə edilə bilərmi?
12. SMS göndərilməsi uğursuz olduqda sistem necə davranmalıdır?
13. Balansların məlumat mənbəyi və göstərilmə formatı nədir?

### 3.4. Assumptions və test məlumatları

Aktiv test istifadəçilərinin, məlum balansların, SMS koduna çıxışın və zaman ölçmə imkanının mövcudluğu fərz edilir. Hər test müstəqil icra olunur. Xəta mesajlarının dəqiq mətni müəyyən edilmir.

| Parametr | Nümunə dəyər |
|---|---|
| İstifadəçi A | Aktiv, qeydiyyatdan keçmiş |
| Telefon | `+994501234567` |
| Düzgün şifrə | `Azpay123` |
| Yanlış şifrə | `Wrong123` |
| Cari hesab | 1500.00 AZN |
| Kart hesabı | 250.00 AZN |
| SMS | Sistem tərəfindən generasiya edilmiş kod |

### 3.5. Requirement-Based Test Cases

| Test Case ID | Tələb | Başlıq | Növ | Prioritet | İlkin şərtlər | Test məlumatları | Test addımları | Gözlənilən nəticə |
|---|---|---|---|---|---|---|---|---|
| LOGIN_TC_001 | LR-01, LR-05, LR-06 | Düzgün məlumatlar və SMS kodu ilə uğurlu giriş | Positive, Functional, E2E | Critical | Aktiv, bloklanmamış hesab; balanslar məlumdur | +994501234567; Azpay123; cari SMS kodu | 1. Giriş ekranını aç. 2. Telefonu daxil et. 3. Şifrəni daxil et. 4. Girişi başlat. 5. Kodu 60 saniyə tamam olmadan daxil et. 6. Təsdiqlə. | Kod qəbul edilir, ana səhifə açılır, 1500.00 AZN və 250.00 AZN balansları göstərilir. |
| LOGIN_TC_002 | LR-02 | Yanlış prefiksli telefonun rədd edilməsi | Negative, EP | High | Giriş ekranı açıqdır | +995501234567; 0501234567 | 1. Nömrəni daxil et. 2. Formatı düzgün şifrə daxil et. 3. Girişə cəhd et. 4. Hər dəyər üçün təkrarla. | +994 prefiksinə uyğun olmayan nömrə qəbul edilmir; SMS mərhələsinə keçilmir. |
| LOGIN_TC_003 | LR-02 | Telefon nömrəsinin sərhəd uzunluqları | BVA | High | Giriş ekranı açıqdır; 9 rəqəmli nömrə qeydiyyatlıdır | +99450123456 (8); +994501234567 (9); +9945012345678 (10) | 1. Nömrəni daxil et. 2. Düzgün şifrəni daxil et. 3. Girişə cəhd et. 4. Hər dəyər üçün təkrarla. | 8 və 10 rəqəm qəbul edilmir; 9 rəqəmli düzgün nömrə ilə SMS mərhələsinə keçilir. |
| LOGIN_TC_004 | LR-02 | Telefonda rəqəm olmayan simvollar | Negative, EP | Medium | Giriş ekranı açıqdır | +99450A234567; +99450@234567 | 1. Nömrəni daxil etməyə çalış. 2. Formatı düzgün şifrə daxil et. 3. Girişə cəhd et. 4. Digər dəyərlə təkrarla. | Hərf və xüsusi simvol olan nömrə etibarlı qəbul edilmir; autentifikasiya baş vermir. |
| LOGIN_TC_005 | LR-03 | Şifrənin minimum və maksimum sərhəd uzunluqları | BVA | High | 8, 9, 15, 16 simvolluq düzgün şifrəli aktiv hesablar; bloklanma yoxdur | Azpay12 (7); Azpay123 (8); Azpay1234 (9); Azpay1234567890 (15); Azpay12345678901 (16); Azpay123456789012 (17) | 1. Giriş ekranını aç. 2. Müvafiq telefonu daxil et. 3. Test şifrəsini daxil et. 4. Girişə cəhd et. 5. Bütün dəyərlər üçün təkrarla. | 7 və 17 simvol qəbul edilmir; 8, 9, 15, 16 simvolluq düzgün şifrələrlə SMS mərhələsinə keçilir. |
| LOGIN_TC_006 | LR-03 | Şifrədə böyük hərf və rəqəm tələbi | Decision Table | High | Aktiv hesab; hər iterasiyada cəhd sayı 0 | azpay123; Azpayabc; azpayabc; Azpay123 | 1. Qeydiyyatlı telefonu daxil et. 2. Test şifrəsini daxil et. 3. Girişə cəhd et. 4. Hər kombinasiya üçün təkrarla. | Böyük hərf və ya rəqəm olmayan şifrələr qəbul edilmir; hər iki tələbə uyğun düzgün şifrə ilə SMS mərhələsinə keçilir. |
| LOGIN_TC_007 | LR-01, LR-04, LR-05 | Yanlış şifrə ilə girişin rədd edilməsi | Negative, Functional | Critical | Aktiv hesab; cəhd sayı 0 | +994501234567; Wrong123 | 1. Giriş ekranını aç. 2. Düzgün telefonu daxil et. 3. Formatı düzgün, lakin yanlış şifrəni daxil et. 4. Girişi başlat. | Giriş uğursuz olur, SMS göndərilmir, hesab bloklanmır, cəhd sayı 1 olur. |
| LOGIN_TC_008 | LR-04 | İki ardıcıl səhv şifrədən sonra hesabın bloklanmaması | BVA, State Transition | High | Aktiv hesab; cəhd sayı 0 | Wrong123; Azpay123 | 1. Düzgün telefonu daxil et. 2. İki dəfə yanlış şifrə ilə girişə cəhd et. 3. Düzgün şifrəni daxil et. 4. Girişi başlat. | İlk iki cəhd uğursuzdur, hesab bloklanmır, düzgün şifrədən sonra SMS göndərilir. |
| LOGIN_TC_009 | LR-04 | Üç ardıcıl səhv şifrədən sonra bloklanma | Security, State Transition, BVA | Critical | Aktiv hesab; cəhd sayı 0 | +994501234567; Wrong123 | 1. Telefonu daxil et. 2. Birinci yanlış cəhdi et. 3. İkinci yanlış cəhdi et. 4. Üçüncü yanlış cəhdi et. 5. Hesab statusunu yoxla. | İlk iki cəhddə hesab aktiv qalır; üçüncü cəhddən sonra 15 dəqiqə bloklanır. |
| LOGIN_TC_010 | LR-04 | Bloklanma bitmədən düzgün şifrə ilə girişin rədd edilməsi | Security, Negative, BVA | Critical | Hesab üç səhv cəhddən sonra bloklanıb | Azpay123; 14 dəq. 59 san. | 1. Bloklanma vaxtını qeyd et. 2. 14:59 sonra düzgün məlumatlarla giriş sorğusu göndər. 3. Cavabı yoxla. | Giriş rədd edilir; SMS mərhələsinə keçilmir. |
| LOGIN_TC_011 | LR-04 | Bloklanma müddətindən sonra hesabın aktivləşməsi | Positive, State Transition, BVA | High | Hesab bloklanıb; müddət ərzində əlavə cəhd edilməyib | Azpay123; 15 dəq. 1 san. | 1. Bloklanma vaxtını qeyd et. 2. 15:01 gözlə. 3. Telefonu daxil et. 4. Düzgün şifrəni daxil et. 5. Girişi başlat. | Hesab bloklanmış vəziyyətdə deyil; SMS göndərilir. |
| LOGIN_TC_012 | LR-05 | Göndərilən SMS kodunun formatı | Functional, Integration | High | Aktiv hesab; SMS xidməti əlçatandır | +994501234567; Azpay123 | 1. Telefonu daxil et. 2. Şifrəni daxil et. 3. Girişi başlat. 4. SMS-i yoxla. 5. Kodun uzunluğunu və simvollarını yoxla. | SMS müvafiq telefona göndərilir; kod tam 4 rəqəmdən ibarətdir. |
| LOGIN_TC_013 | LR-05, LR-06 | SMS kodunun etibarlılıq müddətinin sərhədləri | Security, BVA | Critical | SMS mərhələsi; hər iterasiyada yeni autentifikasiya və kod | Cari SMS kodu; 59, 60, 61 saniyə | 1. Kodu əldə et və başlanğıc vaxtını qeyd et. 2. 59-cu saniyədə təsdiq sorğusu göndər. 3. Yeni autentifikasiya başlat və 60-cı saniyədə təkrarla. 4. Yeni autentifikasiya başlat və 61-ci saniyədə təkrarla. | 59: qəbul edilir; 60: TBD – Requirement Clarification Needed; 61: rədd edilir. |

**State Transition modeli:** Aktiv (0 səhv) → Aktiv (1 səhv) → Aktiv (2 səhv) → Bloklanmış (3 səhv) → 15 dəqiqədən sonra aktiv. Sayğacın sıfırlanma qaydası ayrıca dəqiqləşdirilməlidir.

**SMS zaman modeli:** 59 saniyə — etibarlı; 60 saniyə — dəqiqləşdirilməlidir; 61 saniyə — etibarsız. Zaman yoxlamaları server vaxtına əsaslanmalıdır.

### 3.6. Additional Risk-Based Test Cases

| Test Case ID | Tələb / risk | Başlıq | Növ | Prioritet | İlkin şərtlər | Test məlumatları | Test addımları | Gözlənilən nəticə |
|---|---|---|---|---|---|---|---|---|
| LOGIN_TC_014 | LR-05, LR-06, R-02 | Yanlış SMS kodu ilə autentifikasiyanın rədd edilməsi | Negative, Security | Critical | Düzgün telefon və şifrə; etibarlı SMS göndərilib | Cari koddan fərqli 4 rəqəmli kod | 1. SMS ekranını aç. 2. Yanlış kodu daxil et. 3. Təsdiqlə. 4. Nəticəni yoxla. | Təklif olunan: kod rədd edilir, ana səhifə və balanslar əlçatan deyil. TBD: xəta mesajı, cəhd limiti, sonrakı davranış. |
| LOGIN_TC_015 | LR-05, LR-06, R-02 | SMS təsdiqlənmədən hesab məlumatlarına girişin qarşısının alınması | Security, Authorization, Authentication Bypass | Critical | SMS təsdiqlənməyib; test mühitində qorunan ekran/API yoxlanıla bilir | +994501234567; Azpay123; SMS təsdiqlənməyib | 1. Düzgün məlumatlarla girişi başlat. 2. SMS mərhələsinə keç. 3. Kodu təsdiqləmə. 4. Dəstəklənən naviqasiya və ya API ilə qorunan məlumatlara müraciət et. 5. Cavabı yoxla. | Təklif olunan: tam autentifikasiya baş vermir, qorunan məlumat və balans təqdim edilmir. TBD: API status kodu və yönləndirmə. |

### 3.7. Requirement Traceability Matrix (RTM)

| Tələb | Test case-lər (LOGIN_ prefiksi ilə) | Coverage Status |
|---|---|---|
| LR-01 | TC_001, TC_007 | Covered |
| LR-02 | TC_002, TC_003, TC_004 | Covered |
| LR-03 | TC_005, TC_006 | Covered |
| LR-04 | TC_007–TC_011 | Partially Covered |
| LR-05 | TC_001, TC_007, TC_012–TC_015 | Partially Covered |
| LR-06 | TC_001, TC_014, TC_015 | Covered |

### 3.8. Test Coverage Summary və Quality Review

| Göstərici | Nəticə |
|---|---|
| Ümumi test case | 15 |
| Requirement-Based | 13 |
| Risk-Based | 2 |
| Critical | 7 (46.7%) |
| High | 7 (46.7%) |
| Medium | 1 (6.7%) |
| Low | 0 |
| Testlə əlaqələndirilmiş tələblər | 6/6 (100%) |
| Tam əhatə olunmuş tələblər | 4 |
| Qismən əhatə olunmuş tələblər | 2 |
| Əhatə olunmamış tələblər | 0 |

AI-nin ilkin keyfiyyət yoxlamasında unikal ID, traceability, duplicate yoxlaması, sərhəd dəyərləri və risk ssenariləri Pass kimi göstərildi. Tələblərin və gözlənilən nəticələrin tam təsdiqi Pending, faktiki test icrası isə Not Executed olaraq qeyd edildi. Bu qiymətlər test icrasının nəticəsi deyil.

## 4. AI nəticələrinin məhdudiyyətləri və sonrakı yoxlama

- 15 test case limiti səbəbindən oxşar validasiya ssenariləri data-driven yanaşma ilə birləşdirildi. SMS replay, başqa istifadəçinin balansı, boş sahələr, qeydiyyatsız nömrə və sayğacın sıfırlanması ayrıca test kimi daxil edilmədi.
- UI dizaynı və texniki sənədlər təqdim edilmədiyindən konkret UI elementləri, xəta mesajları və API status kodları müəyyən edilmədi.
- 100% requirement traceability tam funksional və ya təhlükəsizlik əhatəsi demək deyil.
- TC_005 və TC_006-da yanlış formatlı şifrənin rədd edilməsi təkbaşına format validasiyasının mövcudluğunu sübut etmir: sistem sadəcə yanlış şifrəni rədd edə bilər. Validasiya səviyyəsi və müşahidə edilə bilən nəticə ayrıca dəqiqləşdirilməlidir.
- TC_002 və TC_003-də avtomatik prefiks əlavə edilməsi və ya input mask davranışı tələblərdə göstərilməyib. UI davranışı təsdiqlənməlidir.
- TC_010, TC_011 və TC_013 üçün server vaxtı, şəbəkə gecikməsi və dəqiq sərhəd semantikası nəzərə alınmalıdır.
- Risk-based gözlənilən nəticələr biznes və təhlükəsizlik komandası ilə təsdiqlənməlidir.
- Test məlumatları nümunəvidir; real müştəri məlumatlarından istifadə edilməməlidir.

## 5. Yekun

AI ilkin prompt-un hazırlanması, universallaşdırılması, requirement analysis, risk analysis, test design və RTM hazırlanmasında istifadə edildi. İstifadəçi test obyektini, tələbləri və 15 test case məhdudiyyətini müəyyən etdi. AI-nin hazırladığı nəticələr QA mütəxəssisi tərəfindən nəzərdən keçirilməli, açıq suallar cavablandırılmalı və testlər test mühitində icra edilməlidir.
