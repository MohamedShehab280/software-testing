# Practice API — أسبوع ٥

API محلي للتدريب على اختبار الـAPIs. **مفيش إنترنت، مفيش تنصيب، مفيش حساب** — الجافا بس،
اللي عند الطلبة أصلاً من أسبوع ٣.

---

## التشغيل

```powershell
java -jar practice-api.jar
```

وبعدين افتح **http://localhost:8080**

البورت مشغول؟ `java -jar practice-api.jar --port 8081`

⚠️ **سيب نافذة الـterminal مفتوحة** — ساعة ما تقفلها السيرفر بيقف. وكل request بيتطبع فيها
سطر، وده مفيد جدًا وانت بتشرح: الطلبة بيشوفوا الـrequest بيوصل.

---

## في الجيب تلات حاجات

**١. المحل** على `http://localhost:8080/shop.html` — صفحة منتجات عادية: كارت، ولوجين،
وcheckout. **وكل حاجة فيها request حقيقي** على نفس الـAPI.
🔴 **دي اللي تفتح عليها DevTools في أول السكشن** — بديل saucedemo، ومن غير نت.

**٢. واجهة client** على `http://localhost:8080` — تختار الـmethod، تكتب الـURL، تبعت،
وتشوف الـstatus والوقت والهيدرز والـbody. **الطالب مش محتاج ينزّل أي حاجة.**

**٣. الـAPI نفسه** على `/api/...`

**٤. Collection Runner** على `http://localhost:8080/runner.html` — **ده بتاع أسبوع ٦.**
collection كاملة + collection variables + بوكس Tests بـ`pm.test`/`pm.expect` +
**Run all** + import/export بصيغة Postman v2.1 الحقيقية.

🔴 **ليه موجود:** Postman شال الـScratch Pad، والـcollections والـRunner بقوا محتاجين
حساب — يعني **مش هيشتغلوا في المعمل**. الصفحة دي بتعمل نفس الحاجة محليًا،
**وبنفس الـsyntax بالحرف**، والـexport بيتفتح في Postman العادي.
التفاصيل في `Week 6/README.md`.

⚠️ **لو فتح `shop.html` بالدبل كليك على الملف** — الصفحة بتوجّه الطلبات على
`localhost:8080` تلقائيًا فبتشتغل، وبتطلّع شريط دهبي بيقوله يفتح العنوان الصح.
ولو السيرفر واقف، بتقول كده صراحة بدل ما تفضل بيضا.

---

## الـEndpoints

| Method | Endpoint | بيرجّع | بيعلّم إيه |
|---|---|---|---|
| GET | `/api/products` | 200 | القراءة · هيدر `X-Total-Count` |
| GET | `/api/products?category=bags` | 200 | الـquery parameter |
| GET | `/api/products/1` | 200 | resource واحد بالـid |
| GET | `/api/products/999` | **404** | نفس الـrequest لحاجة مش موجودة |
| GET | `/api/products/abc` | **400** | id مش رقم |
| POST | `/api/products` | **201** | الإنشاء · هيدر **`Location`** |
| POST | `/api/products` ناقص حقل | **400** | الـvalidation |
| POST | `/api/products` اسم مكرر | **409** | التعارض |
| PUT | `/api/products/2` كامل | 200 | الاستبدال |
| PUT | `/api/products/2` ناقص | **400** | 🔑 **ده اللي بيفهّمهم PUT من PATCH** |
| PATCH | `/api/products/2` | 200 | التعديل الجزئي |
| DELETE | `/api/products/5` | **204** | نجاح من غير body |
| POST | `/api/login` | 200 + token | الـauthentication |
| POST | `/api/login` غلط | **401** | |
| GET | `/api/secret` | **401** / 200 | الـBearer token |
| GET | `/api/slow` | 200 بعد **٣ ثواني** | ليه الـtimeout |
| GET | `/api/boom` | **500** | 5xx = عيب تكتب عنه تقرير |
| GET | `/api/teapot` | **418** | نكتة ١٩٩٨ ولسه في المعيار |
| GET | `/api/orders` | 200 | طلبات المحل |
| POST | `/api/orders` | **201** | الـcheckout · هيدر `Location` · 400 لو ناقص |
| POST | `/api/reset` | 200 | رجّع الخمس منتجات ومسح الطلبات |

🔑 **الميزة اللي مش هتلاقيها في أي API على النت:** إنك **بتتحكم في الـstatus code**.
عايز تورّيهم 500؟ endpoint جاهز. 409؟ جاهز.

**اتجرّبوا كلهم** (٢١ نوفمبر ٢٠٢٦) — ١٩ request من الـcollection، كلهم رجّعوا الـstatus المتوقّع.

---

## Postman

```
Import  →  SE2 Week 5 - Practice API.postman_collection.json
Import  →  SE2 Week 5 - Local.postman_environment.json
```

وبعدين اختار **SE2 Week 5 - Local** من قايمة الـenvironment فوق على اليمين.

الـcollection **٢٤ طلب** في خمس فولدرات، متقسّمة زي السكشن:
**Read · Write · Auth · Orders · When things go wrong**.

**اتجرّبوا كلهم على السيرفر** (٢٩ نوفمبر ٢٠٢٦) — ٢٤ طلب، كلهم رجّعوا الـstatus المتوقّع.

وفيها حاجتين شغّالين لوحدهم:
- طلب الـ**login** بيحفظ الـtoken في متغيّر، فطلب `/api/secret` بياخده **من غير ما تنسخ حاجة**
- طلب الـ**POST** بيحفظ الـid الجديد، فالـ**DELETE** بيمسح اللي اتعمل حالًا
- فولدر **Orders** هو نفس الطلبات اللي **المحل** بيبعتها لما تدوس Checkout — افتح
  `shop.html` واشتري حاجة، وبعدين شغّل `GET all orders` وهتلاقيها

⚠️ **شغّل `java -jar practice-api.jar` الأول.** من غيره Postman هيقول
`Error: connect ECONNREFUSED`.

---

## الصور اللي محتاجها للسلايدز

افتح Postman، استورد الـcollection، وصوّر **ستة** بس. خلّي النافذة **كبيرة** والثيم **غامق**
عشان يمشي مع الديك.

| # | الصورة | الطلب | ركّز على إيه | السلايدة |
|---|---|---|---|---|
| **1** | الواجهة كلها | `GET all products` | الشكل العام: الـmethod والـURL والـSend والـresponse | تعريف Postman |
| **2** | **الـresponse headers** | `GET all products` → تاب **Headers** | أشّر على **`X-Total-Count: 5`** | الهيدرز |
| **3** | **201 + Location** | `POST create a product` → تاب **Headers** | **`Location: /api/products/6`** والستاتس **201 Created** | POST |
| **4** | **400 برسالة** | `PUT with fields missing` | الستاتس **400** ورسالة الخطأ اللي بتشرح الفرق | PUT مقابل PATCH |
| **5** | **تاب Tests أخضر** | `GET all products` → تاب **Test Results** | التلات tests خضار | الجسر لأسبوع ٦ |
| **6** | **Collection Runner** | شغّل الـcollection كلها | الجدول بتاع النتايج | قفلة الجزء العملي |

حطّهم في `_deck/assets/` بالأسامي:
`postman-1-ui.png` · `postman-2-headers.png` · `postman-3-created.png` ·
`postman-4-badrequest.png` · `postman-5-tests.png` · `postman-6-runner.png`

💡 **لو Postman مرضيش يشتغل من غير حساب** — مفيش مشكلة. الديك هيشتغل بصور الواجهة
المحلية بدالها، وتقول للطلبة: «دي الأداة اللي الشغل بيستخدمها، وهي نفس اللي عملناه.»

---

## إعادة البناء

```powershell
cd "D:\______Work\Menofia University\1st Term 2026-2027\Software Engineering - 2\Week 5\Practice API"
javac --release 11 -d out src/PracticeApi.java
jar --create --file practice-api.jar --main-class PracticeApi -C out . -C src web
```

`--release 11` عشان الـjar يشتغل على أي JDK من ١١ وفوق — الطلبة عندهم ١١، وانت عندك ٢١.

**الملفات:**
- `src/PracticeApi.java` — السيرفر كله، ملف واحد، `com.sun.net.httpserver` بس
- `src/web/index.html` — واجهة الـclient
- `practice-api.jar` — ١٣ كيلوبايت، ده اللي بيتوزّع

---

## للتوزيع على الطلبة

ارفع **`practice-api.jar`** بس على الريبو (branch أسبوع ٥) — ١٣ كيلوبايت، مش هيضايق حد.
الـsource كمان لو حابب يبصّوا، بس مش ضروري.

⛔ **متحطش** الـcollection بتاعة Postman في الريبو قبل السكشن — فيها الإجابات.
