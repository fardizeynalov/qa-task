## Biznes analitikə suallar — aydın olmayan məqamlar

| № | Tələb | Aydın olmayan məqam | BA-ya sual                                                                                                                                     |
|---|-------|---------------------|------------------------------------------------------------------------------------------------------------------------------------------------|
| 1 | LR-01 (giriş) | Qeydiyyatsız nömrə ilə giriş | Qeydiyyatda olmayan nömrə ilə giriş cəhd edilərsə nə baş verir? Hansı mesaj göstərilir?                                                        |
| 2 | LR-02 (telefon formatı) | Prefiksin daxil edilməsi və simvollar | İstifadəçi +994 prefiksini özü yazmalıdır, yoxsa prefiks avtomatik frontdan gəlir? Boşluq və tire qəbul olunurmu?                              |
| 3 | LR-03 (şifrə) | Validasiyanın harada aparılması | Bu şifrə qaydası girişdə yoxlanılır, yoxsa yalnız qeydiyyatda? Tələb giriş ekranı üçün yazılıb, amma girişdə format validasiyası adətən olmur. |
| 4 | LR-04 (bloklanma) | Blokdan sonrakı davranış | Blok bitəndən sonra səhv cəhd sayğacı sıfırlanırmı? Təkrar bloklarda blok müddəti artırmı?                                                     |
| 5 | LR-05 (SMS kodu) | Səhv kod üçün limit | Səhv SMS kodu üçün cəhd limiti varmı? Limit olmasa, brute-force riski yaranır.                                                                 |
| 6 | LR-05 (SMS kodu) | Kodun yenidən göndərilməsi | Kodu yenidən göndərmək mümkündürmü? Neçə dəfə və hansı fasilə ilə?                                                                             |
| 7 | LR-05 (SMS kodu) | Köhnə kodun statusu | Yeni kod göndəriləndə əvvəlki kod etibarsız olurmu?                                                                                            |
| 8 | LR-06 (ana səhifə) | Hesabı olmayan istifadəçi | İstifadəçinin heç bir hesabı yoxdursa, ana səhifədə nə göstərilir?                                                                             |
| 9 | LR-06 (ana səhifə) | Sessiya və çıxış | Sessiya nə qədər aktiv qalır və nə vaxt bitir? Çıxış (logout) necə işləyir?                                                                    |


## Test Case-lər

**Ön şərt (bütün TC-lər üçün):** Test mühitində qeydiyyatdan keçmiş aktiv hesab var: `+994501234567`, şifrə `Test1234`. Hesab bloklanmayıb, telefon SMS qəbul edir.

| ID    | Ad                                                                                                                           | Addımlar                                                                                                                                                                                                              | Gözlənilən nəticə                                                                                                                                                 | Prioritet |
|-------|------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------|-----------|
| TC-01 | Düzgün məlumatlarla uğurlu giriş (LR-01, LR-05, LR-06)                                                                       | 1. Giriş səhifəsini aç<br>2. Telefon: `+994501234567`<br>3. Şifrə: `Test1234`<br>4. "Daxil ol" düyməsini bas<br>5. Gələn 4 rəqəmli SMS kodunu 60 saniyə ərzində daxil et                                              | SMS kodu göndərilir. Kod qəbul olunur, istifadəçi ana səhifəyə yönləndirilir və hesablarının balansını görür                                                      | Yüksək    |
| TC-02 | Telefon: +994-dən sonra 8 rəqəm (aşağı sərhəd), yalnız frontend deyil API-da da bu validasiyanın olduğunu yoxlamaq (LR-02)   | 1. Telefon: `+99450123456` (8 rəqəm)<br>2. Şifrə: `Test1234`<br>3. "Daxil ol" bas                                                                                                                                     | Validasiya xətası: "Telefon nömrəsi yanlış formatdadır". SMS göndərilmir                                                                                          | Yüksək    |
| TC-03 | Telefon: +994-dən sonra 10 rəqəm (yuxarı sərhəd), yalnız frontend deyil API-da da bu validasiyanın olduğunu yoxlamaq (LR-02) | 1. Telefon: `+9945012345678` (10 rəqəm)<br>2. Şifrə: `Test1234`<br>3. "Daxil ol" bas                                                                                                                                  | Validasiya xətası göstərilir və ya 10-cu rəqəmi daxil etmək mümkün olmur. SMS göndərilmir                                                                         | Yüksək    |
| TC-04 | Telefon +994 ilə başlamır (LR-02)                                                                                            | 1. Telefon: `0501234567`<br>2. Şifrə: `Test1234`<br>3. "Daxil ol" bas<br>4. Eyni addımları `+995501234567` ilə təkrarla                                                                                               | Hər iki halda validasiya xətası göstərilir. SMS göndərilmir                                                                                                       | Orta      |
| TC-05 | Şifrə: 7 simvol (aşağı sərhəd), bütün şifrə case-lərini API səviyyəsində də yoxlamaq lazımdr (LR-03)                         | 1. Telefon: `+994501234567`<br>2. Şifrə: `Test123` (7 simvol)<br>3. "Daxil ol" bas                                                                                                                                    | Validasiya xətası: "Şifrə 8–16 simvol olmalıdır". SMS göndərilmir                                                                                                 | Yüksək    |
| TC-06 | Şifrə: 8 simvol (aşağı sərhəd) - bu case TC-01-də zatən yoxlanılır (LR-03)                                                   | Ön şərt: hesabın şifrəsi `Test1234` (8 simvol)<br>1. Telefon: `+994501234567`<br>2. Şifrə: `Test1234`<br>3. "Daxil ol" bas                                                                                            | Şifrə qəbul olunur, SMS kodu göndərilir                                                                                                                           | Yüksək    |
| TC-07 | Şifrə: 16 simvol (yuxarı sərhəd) (LR-03)                                                                                     | Ön şərt: hesabın şifrəsi `Test123456789012` (16 simvol)<br>1. Telefon: `+994501234567`<br>2. Şifrə: `Test123456789012`<br>3. "Daxil ol" bas                                                                           | Şifrə qəbul olunur, SMS kodu göndərilir                                                                                                                           | Yüksək    |
| TC-08 | Şifrə: 17 simvol (yuxarı sərhəd + 1) (LR-03)                                                                                 | 1. Telefon: `+994501234567`<br>2. Şifrə: `Test1234567890123` (17 simvol)<br>3. "Daxil ol" bas                                                                                                                         | Validasiya xətası göstərilir və ya 17-ci simvolu daxil etmək mümkün olmur. SMS göndərilmir                                                                        | Yüksək    |
| TC-09 | Şifrədə böyük hərf yoxdur (LR-03)                                                                                            | 1. Telefon: `+994501234567`<br>2. Şifrə: `test1234`<br>3. "Daxil ol" bas                                                                                                                                              | Validasiya xətası: "Şifrədə ən azı bir böyük hərf olmalıdır". SMS göndərilmir                                                                                     | Orta      |
| TC-10 | Şifrədə rəqəm yoxdur (LR-03)                                                                                                 | 1. Telefon: `+994501234567`<br>2. Şifrə: `Testtest`<br>3. "Daxil ol" bas                                                                                                                                              | Validasiya xətası: "Şifrədə ən azı bir rəqəm olmalıdır". SMS göndərilmir                                                                                          | Orta      |
| TC-11 | Ardıcıl 3 səhv şifrədən sonra bloklanma (LR-04, M-1)                                                                         | 1. Telefon: `+994501234567`<br>2. Formatca düzgün, amma səhv şifrə `Wrong123` ilə 3 dəfə ardıcıl "Daxil ol" bas<br>3. Dərhal 4-cü cəhddə düzgün şifrə `Test1234` daxil et                                             | 3-cü səhv cəhddən sonra hesabın 15 dəqiqəlik bloklandığı barədə mesaj göstərilir. 4-cü cəhddə düzgün şifrə ilə **giriş mümkün olmur**, SMS göndərilmir            | Yüksək    |
| TC-12 | Blokun 15 dəqiqədən sonra açılması (LR-04)                                                                                   | 1. TC-11-in 1–2 addımlarını icra et<br>2. 14 dəqiqə sonra düzgün şifrə ilə giriş et<br>3. 15 dəqiqə tamam olandan sonra düzgün şifrə ilə yenidən giriş et                                                             | Addım 2: hesab hələ bloklanıb, giriş mümkün deyil<br>Addım 3: şifrə qəbul olunur, SMS kodu göndərilir                                                             | Orta      |
| TC-13 | 2 səhv cəhddən sonra düzgün şifrə — sayğac sıfırlanır (LR-04)                                                                | 1. Səhv şifrə `Wrong123` ilə 2 dəfə "Daxil ol" bas<br>2. Düzgün şifrə `Test1234` ilə daxil ol, SMS kodunu daxil et, sonra çıxış et<br>3. Yenidən səhv şifrə ilə 1 dəfə cəhd et<br>4. Yenidən doğru şifrə ilə cəhd et  | Addım 2: giriş uğurludur, blok yoxdur<br>Addım 3: hesab bloklanmır (səhv cəhd sayğacı uğurlu girişdən sonra sıfırlanıb)<br>Addım 4: hesaba login mümkün olmalıdır | Orta      |
| TC-14 | Vaxtı bitmiş SMS kodu (LR-05, M-2)                                                                                           | 1. Düzgün telefon və şifrə ilə "Daxil ol" bas<br>2. SMS kodu gəldikdən sonra 61 saniyə gözlə<br>3. Kodu daxil et<br>4. Eyni yoxlamanı 2 dəqiqə gözləyərək təkrarla                                                    | Hər iki halda xəta: "Kodun müddəti bitib". Giriş mümkün olmur, yeni kod istəmək təklif olunur                                                                     | Yüksək    |
| TC-15 | Səhv SMS kodu (LR-05)                                                                                                        | 1. Düzgün telefon və şifrə ilə "Daxil ol" bas<br>2. SMS gəldikdən sonra 60 saniyə ərzində başqa 4 rəqəmli kod daxil et (məs. `0000`)                                                                                  | Xəta: "Kod yanlışdır". İstifadəçi ana səhifəyə yönləndirilmir                                                                                                     | Yüksək    |


## Bug Report-lar

---

### BUG-001: Ardıcıl 3 səhv şifrədən sonra hesab bloklanmır və 4-cü cəhddə düzgün şifrə ilə giriş uğurlu olur

| Sahə | Dəyər                                                 |
|------|-------------------------------------------------------|
| **Severity** | Critical                                              |
| **Priority** | High (P1)                                             |
| **Növ** | Funksional / Təhlükəsizlik                            |
| **Modul / Komponent** | Auth → Login (şifrə yoxlanışı)                        |
| **Pozulan tələb** | LR-04                                                 |
| **Əlaqəli test case** | TC-11 (uğursuz)                                       |
| **Mühit** | Test , build versiya, brauzer / app versiyası         |
| **Təkrarlanma** | 3/3 (100%)                                            |

**Ön şərt:**
- Aktiv test hesabı: `+994501234567`, şifrə `Test1234`
- Hesab bloklanmayıb, səhv cəhd sayğacı sıfırdır (son uğurlu girişdən sonra səhv cəhd edilməyib)

**Addımlar:**
1. Giriş səhifəsini aç
2. Telefon: `+994501234567`, şifrə: `Wrong123` daxil et, "Daxil ol" bas
3. 2-ci addımı daha 2 dəfə təkrarla (cəmi 3 ardıcıl səhv cəhd)
4. Dərhal düzgün şifrə `Test1234` ilə "Daxil ol" bas

**Gözlənilən nəticə:**
- 3-cü səhv cəhddən sonra hesab 15 dəqiqəlik bloklanır və istifadəçiyə müvafiq mesaj göstərilir
- 4-cü addımda düzgün şifrə ilə giriş **mümkün olmur**, SMS kodu göndərilmir

**Faktiki nəticə:**
- 3 səhv cəhddən sonra bloklanma mesajı göstərilmir
- 4-cü addımda düzgün şifrə qəbul olunur və SMS kodu göndərilir. Giriş axını davam edir

**Təsir (Impact):**
Brute-force qorunması işləmir. Attacker şifrəni limitsiz sayda yoxlaya bilər. Bu, bank hesablarına icazəsiz giriş riski yaradır.

**API səviyyəsində sübut** *(nümunə olaraq qeyd etmişəm)*:
```
POST /api/v1/auth/login   {"phone":"+994501234567","password":"Wrong123"}  → 401  (1-ci cəhd)
POST /api/v1/auth/login   {"phone":"+994501234567","password":"Wrong123"}  → 401  (2-ci cəhd)
POST /api/v1/auth/login   {"phone":"+994501234567","password":"Wrong123"}  → 401  (3-cü cəhd) — gözlənilən: 423 / ACCOUNT_LOCKED
POST /api/v1/auth/login   {"phone":"+994501234567","password":"Test1234"}  → 200  OTP_SENT — gözlənilən: 423 / ACCOUNT_LOCKED
```
Problem UI-dan asılı deyil, backend səviyyəsində təkrarlanır.

**Ehtimal olunan root cause:**
Səhv cəhd sayğacı artırılmır və ya blok statusu login zamanı yoxlanılmır. DB-də istifadəçinin failed_attempts / locked_until sahələrinin dəyərini yoxlamaq tövsiyə olunur.

**Əlavələr:**
- Ekran videosu:
- Network log (HAR) - ola bilər ki bloklanma netüork səviyyəsində rate limiting ilə tənzimlənir. Bu səbəbdən HAR əlavə edərdim

**Avtomatlaşdırma / regression:**
Fix-dən sonra API regression suite-ə automation test əlavə olunacaq. Bundan əlavə, 15 dəqiqədən sonra blokun açılması da yoxlanılmalıdır (TC-12).

---

### BUG-002: SMS (OTP) kodu 60 saniyədən sonra da qəbul olunur — kodun etibarlılıq müddəti yoxlanmır

| Sahə | Dəyər |
|------|-------|
| **Severity** | Major |
| **Priority** | High (P1) |
| **Növ** | Funksional / Təhlükəsizlik |
| **Modul / Komponent** | Auth → OTP yoxlanışı |
| **Pozulan tələb** | LR-05 |
| **Əlaqəli test case** | TC-14 (uğursuz) |
| **Mühit** | Test, build versiya, brauzer / app versiyası |
| **Təkrarlanma** | 3/3 (100%) |

**Ön şərt:**
- Aktiv test hesabı: `+994501234567`, şifrə `Test1234`
- Hesab bloklanmayıb

**Addımlar:**
1. Telefon `+994501234567` və şifrə `Test1234` ilə "Daxil ol" bas
2. SMS kodunun gəldiyi vaxtı qeyd et (məs. `17:00:00`)
3. 61 saniyə gözlə
4. `17:01:01`-da alınan kodu daxil et və təsdiqlə

**Gözlənilən nəticə:**
- Kod rədd edilir: "Kodun müddəti bitib"
- İstifadəçi ana səhifəyə yönləndirilmir, yeni kod istəmək təklif olunur

**Faktiki nəticə:**
- Kod qəbul olunur, istifadəçi ana səhifəyə yönləndirilir və hesab balanslarını görür

**Təsir (Impact):**
OTP-nin qısa ömrü 2FA-in əsas qoruma mexanizmidir. Bu mexanizm işləmədiyi üçün ələ keçirilmiş və ya köhnə OTP kodu ilə giriş mümkün olur.

**API səviyyəsində sübut** *(nümunə olaraq qeyd etmişəm)*:
```
POST /api/v1/auth/login       → 200  OTP_SENT   (server vaxtı: 17:00:00)
POST /api/v1/auth/otp/verify  {"code":"4821"}  (server vaxtı: 17:01:01) → 200 + token
Gözlənilən: 400 / OTP_EXPIRED
```

**Ehtimal olunan root cause:**
Ya OTP TTL server tərəfində yoxlanılmır (yalnız UI-dakı taymerə güvənilir), ya da TTL konfiqurasiyada 60 saniyədən uzun təyin olunub (məs. 300 s). Konfiqurasiya dəyərini yoxlamaq tövsiyə olunur.

**Əlavə yoxlanmalı məqamlar:**
- Kodun dəqiq hansı müddətdən sonra rədd edildiyini tapmaq (sərhəd: 59 s / 61 s, sonra 5 dəq, 10 dəq ve s.)
- Eyni kodun ikinci dəfə istifadə oluna bilib-bilmədiyi (replay)

**Əlavələr:**
- Ekran videosu (saat görünür)
- Network log (HAR)

---

## Prioritet — ilk olaraq icra ediləcək 3 test


**Əsas prinsip:** UI-dakı qaydaları yan keçmək asandır, məsələn sorğunu Postman-dan birbaşa göndərməklə. Real qoruma backend-də olmalıdır, ona görə təhlükəsizlik qaydaları birbaşa API-dən yoxlanılır.

| Sıra | Test | Səviyyə | Addımlar (qısa) | Gözlənilən nəticə | Niyə ilk növbədə                                                                                           |
|------|------|---------|-----------------|-------------------|------------------------------------------------------------------------------------------------------------|
| 1 | Uğurlu giriş — tam axın (smoke) | UI + API | Telefon + şifrə → SMS kodu → ana səhifə | Hər addımda düzgün status kodu və cavab. Ana səhifədə balans görünür və düzgün hesaba aiddir | Gündəlik istifadə olunan əsas biznes axınıdır ona görə ilk olaraq bu case-i yoxlaayrdım                    |
| 2 | Ardıcıl 3 səhv şifrədən sonra bloklanma (LR-04) | API | Login endpoint-inə 3 ardıcıl səhv şifrə göndər, 4-cü sorğuda düzgün şifrə göndər | Hesab bloklanır, 4-cü sorğuda düzgün şifrə də rədd edilir | Brute-force hücumu UI ilə yox, skriptlə edilir. Qayda yalnız UI-da işləyirsə, faktiki olaraq qoruma yoxdur |
| 3 | SMS kodunu (OTP) yan keçmək mümkün deyil | API | Düzgün şifrədən sonra OTP-ni təsdiqləmədən balans endpoint-inə sorğu göndər: (a) şifrə addımından qayıdan token/session ilə, (b) token olmadan | `401` / `403`, balans qaytarılmır. Tam giriş tokeni yalnız düzgün OTP-dən sonra verilir | Bu bug olsa, ikinci faktor tamamilə mənasız olur. Tələblərdə açıq yazılmasa da, ən kritik API riskidir     |


### Bu ardıcıllığın əsaslandırılması

- **Risk-based testing:** Bank sahəsində prioritet "harada bug olsa zərər ən böyük olar?" sualı ilə müəyyən edilir. Bank girişində ən böyük zərər icazəsiz girişdir. Buna görə ilk üçlüyə həm bloklanma, həm də OTP-nin yan keçilməsini qoyardım.
- **Əvvəlcə smoke:** Əsas axın işləmirsə, təhlükəsizlik testlərini də icra etmək mümkün olmur.
- **Format validasiyası (sərhəd dəyərləri) sonrakı mərhələdədir:** Bu testlər API-də də aparılmalıdır, məsələn birbaşa 17 simvollu şifrə göndərməklə. Lakin onların riski daha aşağıdır, avtomatlaşdırılması isə asandır.

