# AI Usage Documentation

## 1. AI alətinə (ChatGPT, Claude və s.) LR-01…LR-06-nı ver və test case-lər yaratmasını istə. Promptu və cavabı olduğu kimi saxla.

- AI Tool: ChatGPT
- Session public link: https://chatgpt.com/share/6b0e843b-82cc-83ed-a37d-b22d7d50c5c3
- Feature: AzPay Login
- Requirements: LR-01 – LR-06
- Objective: AI-assisted test case generation
- Number of generated test cases: 15


### Necə etdim?

1. Login funksiyası üçün AI-a test case-lər yazdıracam. Mənə hər hansı AI alətinə effektiv test case-lər yazdıra biləcəyim prompt hazırla. Dedim və promtu hazırlatdım.
2. Daha sonra, yaradılan prompta uyğun olaraq requirements əlavə edib test case-lər hazırlamasını istədim. Chat-a yuxarıdakı public linkdən keçid edə bilərsiniz.

---



### AI-ın cavabı:

Verilən prompta uyğun olaraq ChatGPT linkdəki cavabı hazırladı. Cavab çox uzun olduğundan link kimi əlavə edirəm: https://chatgpt.com/share/6b0e843b-82cc-83ed-a37d-b22d7d50c5c3

---

# 2. AI-ın cavabından 3 yaxşı və 3 zəif və ya səhv test case seç. Niyə belə düşündüyünü izah et.

## Yaxşı test case-lər

### 1. TC_LOGIN_001 — Düzgün məlumatlarla uğurlu giriş (E2E)
**Niyə yaxşıdır:**
- Əsas axını başdan sona bir testdə yoxlayır: nömrə + şifrə → SMS kodu → ana səhifə → balans (LR-01, 02, 03, 05, 06). Smoke və regression zamanı ilk işə salınan test budur.
- Test data konkretdir: +994501234567, Azpay123, 1 250.50 AZN / 350.00 AZN.
- Expected Result-ı yoxlamaq olur. "Balans görünür" kimi ümumi ifadə yoxdur, konkret məbləğ yazılıb.
- Hər addımın öz gözlənilən nəticəsi var.

**Qeyd:** Technique sahəsində "Decision Table Testing" yazılıb. Bu isə sadə positive E2E ssenaridir, decision table burada tətbiq olunmayıb.

### 2. TC_LOGIN_011 — 3 ardıcıl səhv şifrədən sonra bloklanma
**Niyə yaxşıdır:**
- Bank tətbiqi üçün ən kritik risklərdən birini yoxlayır: brute-force qorunması. Critical prioritet əsaslıdır.
- Ən güclü hissə 4-cü addımdır: bloklanmadan sonra **düzgün** şifrə ilə giriş cəhdi. Zəif test case-lər adətən "3-cü cəhddən sonra blok mesajı çıxır" deyib dayanır. Əsl yoxlama isə budur: düzgün şifrə də qəbul edilmir və SMS göndərilmir.
- State transition (Aktiv → Bloklanmış) aydın görünür. TC_010 ilə birlikdə 2/3 cəhd sərhədini əhatə edir.

### 3. TC_LOGIN_015 — Vaxtı bitmiş SMS kodu ilə giriş
**Niyə yaxşıdır:**
- Critical riski yoxlayır: vaxtı bitmiş OTP-nin qəbul edilməsi authentication bypass deməkdir.
- Expected Result yalnız "kod etibarsızdır" demir, "balanslar göstərilmir" də deyir. Yəni nəticə istifadəçi datasının qorunması səviyyəsində yoxlanılır.
- AI 60-cı saniyə üçün qəti nəticə yazmayıb, çünki tələbdə sərhədin daxil olub-olmadığı göstərilməyib. 61 saniyəni seçməsi doğrudur, heç nə uydurmayıb.

---

## Zəif və ya səhv test case-lər

### 1. TC_LOGIN_007 — Böyük hərfi olmayan şifrə (eyni problem: TC_005, TC_006, TC_008)
**Problem: bu test heç vaxt fail ola bilməz.**
- Test istifadəçisinin şifrəsi `Azpay123`-dür. `azpay123` isə sadəcə səhv şifrədir. Format validasiyası olsa da, olmasa da giriş uğursuz olacaq. Deməli test LR-03-ün işlədiyini sübut etmir.
- LR-03 əslində şifrə yaratma və dəyişmə qaydasıdır. Login ekranında format yoxlaması olmaya da bilər. AI bunu Assumptions bölməsində özü etiraf edir, amma 4 test case-i yenə də bu fərziyyə üzərində qurub.
- Expected Result qeyri-müəyyəndir: "Autentifikasiya uğursuz olur". Format xətası mesajı gözlənilir, yoxsa "nömrə və ya şifrə səhvdir"? Bunu bilmədən testin mənası qalmır.

**Necə olmalı idi:** LR-03-ü qeydiyyat və şifrə dəyişmə ekranında yoxlamaq. Boşalan yerlərə daha kritik ssenarilər salmaq olardı: SMS təsdiqi olmadan ana səhifəyə keçid, istifadə olunmuş SMS kodu, səhv SMS kodu.

### 2. TC_LOGIN_012 — 15 dəqiqəlik bloklanma müddəti (899 / 900 / 901 san.)
**Problemlər:**
- **Uydurulmuş qayda:** 900-cü saniyədə "bloklanma bitib" yazılıb. LR-04 sərhədin daxil olub-olmadığını demir. AI eyni məsələni SMS kodunun 60-cı saniyəsi üçün "dəqiqləşdirilməlidir" adlandırıb, burada isə qəti nəticə yazıb. Bu, özü ilə ziddiyyətdir.
- **Praktik deyil:** mobil tətbiqdə əl ilə saniyə dəqiqliyində (899 və 900) cəhd etmək real deyil. Şəbəkə gecikməsi tək başına 1 saniyədən çox ola bilər.
- **Çox uzun:** 3 ayrı icra × 15 dəqiqə = bir test üçün 45 dəqiqədən çox.

**Necə olmalı idi:** manual test üçün praktik sərhədlər götürmək: ~14 dəqiqədə blok davam edir, ~16 dəqiqədə blok açılıb. Dəqiq 900-cü saniyə sərhədini isə API səviyyəsində və ya server vaxtını idarə etməklə (time mocking) ayrıca yoxlamaq, o da tələb dəqiqləşdikdən sonra.

### 3. TC_LOGIN_009 — Bir səhv cəhddən sonra hesabın bloklanmaması
**Problemlər:**
- **Təkrardır:** TC_LOGIN_010 iki səhv cəhddən sonra düzgün şifrəni yoxlayır. Hesab iki səhvdən sonra bloklanmırsa, birindən sonra da bloklanmır, yəni 009 010-un içində var. Promptda "Avoid duplicate and redundant test cases" açıq yazılmışdı. Quality Review-da isə "Test cases do not contain duplicates — Passed" göstərilib.
- **Prioritet uyğunsuzluğu:** eyni tipli iki testdən 009 High, 010 isə Critical-dır.
- **Əsl dəyərli ssenari unudulub:** səhv cəhd sayğacının sıfırlanması (2 səhv → düzgün → yenidən səhv, REC-17) test case-ə salınmayıb, yalnız tövsiyə siyahısında qalıb.

**Necə olmalı idi:** 009-u silib yerinə REC-17-ni (sayğacın sıfırlanması) və ya REC-01-i (SMS təsdiqi olmadan ana səhifəyə keçid) yazmaq.

---
# 3. Tapşırıq 2-də AI-dan istifadə etdinsə, harada etdiyini və onun cavabında nəyi düzəltməli olduğunu yaz.
Tapşırıq 2-də AI-dan (Claude Code) 2.1-dəki funksiyaların və yoxlama skriptinin bəzi hissələrinin yazılmasında istifadə etdim. Kodun bəzi hissələrini AI-a izah etdirdim, API testləri üçün TestNG-ni isə özüm seçdim.

AI API testlərini əvvəlcə ayrıca Maven layihəsi kimi qurmuşdu, mən bunu istəmədim və testləri əsas layihənin src/test/java qovluğuna köçürtdüm.

İlk versiyada pet ID-si int aralığına düşdüyü üçün Integer/Long müqayisəsi uğursuz oldu. Bunu testi işə salanda aşkar edib ID aralığını böyütdüm.

Assertion-larla bağlı sualımdan sonra deletePet-də TestNG və RestAssured yoxlamalarının qarışdığı üzə çıxdı və onu vahid üsluba gətirtdim.

Testləri özüm işə salanda korporativ proxy səbəbindən SSL xətası (PKIX path building failed) aldım. Xətanı AI-a göndərdim və əl ilə verilən parametr əvəzinə həll koda əlavə olundu.

Son dəyişiklikdən sonra 8 API testinin hamısı keçdi.

### 4. Qısa cavab ver (3–4 cümlə): bankda işləyərkən AI alətlərinə hansı məlumatları vermək olmaz və niyə?

Bankda işləyərkən AI alətlərinə müştərilərin şəxsi məlumatları, bank hesabı və kart məlumatları, əməliyyat tarixçəsi, şifrələr, tokenlər və API açarları təqdim edilməməlidir. Həmçinin bankın məxfi sənədləri, daxili sistem arxitekturası və konfidensial mənbə kodları paylaşılmamalıdır. Bu məlumatların paylaşılması informasiya təhlükəsizliyi tələblərinin pozulmasına, məlumat sızmasına, maliyyə və reputasiya itkilərinə səbəb ola bilər. AI alətlərindən istifadə zamanı bankın informasiya təhlükəsizliyi siyasətinə riayət edilməli, anonimləşdirilmiş və ya sintetik test məlumatlarından istifadə olunmalıdır.