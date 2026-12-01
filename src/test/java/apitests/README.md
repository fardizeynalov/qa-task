# Petstore API testləri (Tapşırıq 2.2)

Java 23 + TestNG + RestAssured. Hədəf: https://petstore.swagger.io/v2

## İşə salmaq

```bash
# layihənin kök qovluğundan
mvn test
```

IntelliJ-də: kök qovluqdakı `testng.xml` faylını işə salın.

Hesabat: `target/surefire-reports/index.html`

### SSL xətası (`PKIX path building failed`)

Şəbəkədə HTTPS trafikini yoxlayan korporativ proxy varsa, Java onun sertifikatını tanımır.
macOS-da `BaseApiTest` bunu avtomatik həll edir: JDK sertifikatları ilə macOS Keychain
sertifikatlarını birləşdirib RestAssured-ə verir. Əlavə parametr lazım deyil.
Digər əməliyyat sistemlərində proxy-nin CA sertifikatını JDK-nın `cacerts` anbarına
`keytool -importcert` ilə əlavə etmək lazımdır.

## Ssenarilər

| Sinif | Test | Yoxlanılan |
|---|---|---|
| `PetCrudTest` | `createPet` | POST /pet → 200, id/name/status/category/tags; ID saxlanılır |
| | `getPet` | GET /pet/{id} → 200, adı düzgündür |
| | `updatePetStatus` | PUT /pet → 200, status `sold`; ayrıca GET ilə təsdiq |
| | `deletePet` | DELETE /pet/{id} → 200; sonra GET → 404 `Pet not found` |
| `PetNegativeTest` | `getNonExistentPet` | mövcud olmayan ID → 404 `Pet not found` |
| | `getPetWithInvalidIdFormat` | `/pet/abc` → 404 `NumberFormatException` |
| | `deleteNonExistentPet` | mövcud olmayan pet-i silmək → 404 |
| | `createPetWithMalformedJson` | pozulmuş JSON → 400 `bad input` |

CRUD addımları `dependsOnMethods` ilə ardıcıl icra olunur: biri uğursuz olsa, sonrakılar SKIP olur.

## Qeydlər

- Public Petstore bir neçə server instansiyasında işləyir, yazılan məlumat bəzən dərhal oxunmur.
  Ona görə GET yoxlamaları gözlənilən status gələnə qədər 5 dəfəyə qədər təkrarlanır (`getPetUntilStatus`).
- Müşahidə olunan bug: `POST /pet` sorğusunda `"id": "abc"` (səhv tip) göndəriləndə server
  400 əvəzinə **500** `something bad happened` qaytarır.
