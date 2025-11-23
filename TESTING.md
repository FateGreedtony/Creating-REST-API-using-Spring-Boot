# 🧪 Testing REST API - Complete Test Cases

Dokumentasi lengkap untuk testing semua endpoint REST API Product dengan berbagai skenario.

---

## 📋 **Test Scenarios Overview**

| No | Test Case | Method | Expected Result |
|----|-----------|--------|-----------------|
| 1 | GET All Products (Empty) | GET | 200 OK, Array kosong |
| 2 | GET Product - ID Not Found | GET | 404 Not Found |
| 3 | CREATE Product - Valid Data | POST | 201 Created |
| 4 | CREATE Product - Name Empty | POST | 400 Bad Request |
| 5 | CREATE Product - Quantity Negative | POST | 400 Bad Request |
| 6 | CREATE Product - Price Negative | POST | 400 Bad Request |
| 7 | UPDATE Product - Valid Data | PUT | 200 OK |
| 8 | UPDATE Product - Quantity Negative | PUT | 400 Bad Request |
| 9 | DELETE Product - Valid ID | DELETE | 204 No Content |
| 10 | DELETE Product - ID Not Found | DELETE | 404 Not Found |

---

## 🚀 **Prerequisites**

1. Aplikasi Spring Boot sudah running: `.\mvnw.cmd spring-boot:run`
2. Server berjalan di: `http://localhost:8080`
3. Database H2 kosong (restart aplikasi jika perlu)

---

## 🧪 **Test Cases - PowerShell Commands**

### **Test 1: GET All Products (Awalnya Kosong)**

**Expected:** HTTP 200, array kosong `[]`

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/products" -Method GET
```

**Expected Response:**
```json
[]
```

---

### **Test 2: GET Product - ID Tidak Ada (404 Error)**

**Expected:** HTTP 404, error message "Product not found"

```powershell
try {
    Invoke-RestMethod -Uri "http://localhost:8080/products/999" -Method GET
} catch {
    Write-Host "Status Code: $($_.Exception.Response.StatusCode.value__)"
    $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
    $reader.BaseStream.Position = 0
    $reader.ReadToEnd() | ConvertFrom-Json | Format-List
}
```

**Expected Response:**
```json
{
  "timestamp": "2025-11-22T...",
  "status": 404,
  "error": "Not Found",
  "message": "Product not found with id: 999",
  "path": "/products/999"
}
```

---

### **Test 3: CREATE Product - Data Valid**

**Expected:** HTTP 201, product object dengan ID

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/products" -Method POST -Body '{"name":"Laptop ASUS ROG","quantity":15,"price":15000000}' -ContentType "application/json"
```

**Expected Response:**
```json
{
  "id": 1,
  "name": "Laptop ASUS ROG",
  "quantity": 15,
  "price": 15000000.0
}
```

---

### **Test 4: CREATE Product - Name Kosong (400 Error)**

**Expected:** HTTP 400, error message "Product name is required"

```powershell
try {
    Invoke-RestMethod -Uri "http://localhost:8080/products" -Method POST -Body '{"name":"","quantity":10,"price":5000000}' -ContentType "application/json"
} catch {
    Write-Host "Status Code: $($_.Exception.Response.StatusCode.value__)"
    $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
    $reader.BaseStream.Position = 0
    $reader.ReadToEnd() | ConvertFrom-Json | Format-List
}
```

**Expected Response:**
```json
{
  "timestamp": "2025-11-22T...",
  "status": 400,
  "error": "Bad Request",
  "message": "Product name is required and cannot be blank",
  "path": "/products"
}
```

---

### **Test 5: CREATE Product - Quantity Negatif (400 Error)**

**Expected:** HTTP 400, error message "Product quantity cannot be negative"

```powershell
try {
    Invoke-RestMethod -Uri "http://localhost:8080/products" -Method POST -Body '{"name":"Mouse Gaming","quantity":-5,"price":350000}' -ContentType "application/json"
} catch {
    Write-Host "Status Code: $($_.Exception.Response.StatusCode.value__)"
    $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
    $reader.BaseStream.Position = 0
    $reader.ReadToEnd() | ConvertFrom-Json | Format-List
}
```

**Expected Response:**
```json
{
  "timestamp": "2025-11-22T...",
  "status": 400,
  "error": "Bad Request",
  "message": "Product quantity cannot be negative",
  "path": "/products"
}
```

---

### **Test 6: CREATE Product - Price Negatif (400 Error)**

**Expected:** HTTP 400, error message "Product price cannot be negative"

```powershell
try {
    Invoke-RestMethod -Uri "http://localhost:8080/products" -Method POST -Body '{"name":"Keyboard Mechanical","quantity":30,"price":-850000}' -ContentType "application/json"
} catch {
    Write-Host "Status Code: $($_.Exception.Response.StatusCode.value__)"
    $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
    $reader.BaseStream.Position = 0
    $reader.ReadToEnd() | ConvertFrom-Json | Format-List
}
```

**Expected Response:**
```json
{
  "timestamp": "2025-11-22T...",
  "status": 400,
  "error": "Bad Request",
  "message": "Product price cannot be negative",
  "path": "/products"
}
```

---

### **Test 7: UPDATE Product - Data Valid**

**Expected:** HTTP 200, product object ter-update

**Prerequisites:** Pastikan product dengan ID 1 sudah ada (buat dulu dengan Test 3)

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/products/1" -Method PUT -Body '{"name":"Laptop ASUS ROG Updated","quantity":10,"price":14500000}' -ContentType "application/json"
```

**Expected Response:**
```json
{
  "id": 1,
  "name": "Laptop ASUS ROG Updated",
  "quantity": 10,
  "price": 14500000.0
}
```

---

### **Test 8: UPDATE Product - Quantity Negatif (400 Error)**

**Expected:** HTTP 400, error message "Product quantity must be 0 or greater"

**Prerequisites:** Pastikan product dengan ID 1 sudah ada

```powershell
try {
    Invoke-RestMethod -Uri "http://localhost:8080/products/1" -Method PUT -Body '{"quantity":-10}' -ContentType "application/json"
} catch {
    Write-Host "Status Code: $($_.Exception.Response.StatusCode.value__)"
    $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
    $reader.BaseStream.Position = 0
    $reader.ReadToEnd() | ConvertFrom-Json | Format-List
}
```

**Expected Response:**
```json
{
  "timestamp": "2025-11-22T...",
  "status": 400,
  "error": "Bad Request",
  "message": "Product quantity must be 0 or greater",
  "path": "/products/1"
}
```

---

### **Test 9: DELETE Product - Valid ID**

**Expected:** HTTP 204 No Content (tanpa body)

**Prerequisites:** Pastikan product dengan ID 1 sudah ada

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/products/1" -Method DELETE
```

**Expected Response:**
```
(No response body - HTTP 204)
```

**Verify deletion:**
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/products" -Method GET
```
Product dengan ID 1 tidak ada lagi.

---

### **Test 10: DELETE Product - ID Tidak Ada (404 Error)**

**Expected:** HTTP 404, error message "Product not found"

```powershell
try {
    Invoke-RestMethod -Uri "http://localhost:8080/products/999" -Method DELETE
} catch {
    Write-Host "Status Code: $($_.Exception.Response.StatusCode.value__)"
    $reader = New-Object System.IO.StreamReader($_.Exception.Response.GetResponseStream())
    $reader.BaseStream.Position = 0
    $reader.ReadToEnd() | ConvertFrom-Json | Format-List
}
```

**Expected Response:**
```json
{
  "timestamp": "2025-11-22T...",
  "status": 404,
  "error": "Not Found",
  "message": "Product not found with id: 999",
  "path": "/products/999"
}
```

---

## 🔄 **Complete Test Flow (Step by Step)**

Jalankan test secara berurutan:

```powershell
# Helper function untuk parse error response
function Get-ErrorResponse {
    param($Response)
    try {
        $stream = $Response.GetResponseStream()
        $stream.Position = 0
        $reader = New-Object System.IO.StreamReader($stream)
        $body = $reader.ReadToEnd()
        return $body | ConvertFrom-Json
    } catch {
        return $null
    }
}

# 1. Verify empty database
Write-Host "`n=== Test 1: GET All Products (Empty) ===" -ForegroundColor Cyan
Invoke-RestMethod -Uri "http://localhost:8080/products" -Method GET

# 2. GET non-existent product
Write-Host "`n=== Test 2: GET Product ID 999 (Not Found) ===" -ForegroundColor Cyan
try {
    Invoke-RestMethod -Uri "http://localhost:8080/products/999" -Method GET
} catch {
    Write-Host "Status Code: $($_.Exception.Response.StatusCode.value__)" -ForegroundColor Red
    Get-ErrorResponse $_.Exception.Response | Format-List
}

# 3. CREATE valid product
Write-Host "`n=== Test 3: CREATE Valid Product ===" -ForegroundColor Cyan
$product1 = Invoke-RestMethod -Uri "http://localhost:8080/products" -Method POST -Body '{"name":"Laptop ASUS ROG","quantity":15,"price":15000000}' -ContentType "application/json"
Write-Host "Product created with ID: $($product1.id)" -ForegroundColor Green
$product1 | Format-List

# 4. CREATE product with empty name
Write-Host "`n=== Test 4: CREATE Product - Empty Name ===" -ForegroundColor Cyan
try {
    Invoke-RestMethod -Uri "http://localhost:8080/products" -Method POST -Body '{"name":"","quantity":10,"price":5000000}' -ContentType "application/json"
} catch {
    Write-Host "Status Code: $($_.Exception.Response.StatusCode.value__)" -ForegroundColor Red
    Get-ErrorResponse $_.Exception.Response | Format-List
}

# 5. CREATE product with negative quantity
Write-Host "`n=== Test 5: CREATE Product - Negative Quantity ===" -ForegroundColor Cyan
try {
    Invoke-RestMethod -Uri "http://localhost:8080/products" -Method POST -Body '{"name":"Mouse Gaming","quantity":-5,"price":350000}' -ContentType "application/json"
} catch {
    Write-Host "Status Code: $($_.Exception.Response.StatusCode.value__)" -ForegroundColor Red
    Get-ErrorResponse $_.Exception.Response | Format-List
}

# 6. CREATE product with negative price
Write-Host "`n=== Test 6: CREATE Product - Negative Price ===" -ForegroundColor Cyan
try {
    Invoke-RestMethod -Uri "http://localhost:8080/products" -Method POST -Body '{"name":"Keyboard","quantity":30,"price":-850000}' -ContentType "application/json"
} catch {
    Write-Host "Status Code: $($_.Exception.Response.StatusCode.value__)" -ForegroundColor Red
    Get-ErrorResponse $_.Exception.Response | Format-List
}

# 7. UPDATE product with valid data
Write-Host "`n=== Test 7: UPDATE Product - Valid Data ===" -ForegroundColor Cyan
$updated = Invoke-RestMethod -Uri "http://localhost:8080/products/1" -Method PUT -Body '{"name":"Laptop Updated","quantity":10,"price":14500000}' -ContentType "application/json"
Write-Host "Product updated successfully" -ForegroundColor Green
$updated | Format-List

# 8. UPDATE product with negative quantity
Write-Host "`n=== Test 8: UPDATE Product - Negative Quantity ===" -ForegroundColor Cyan
try {
    Invoke-RestMethod -Uri "http://localhost:8080/products/1" -Method PUT -Body '{"quantity":-10}' -ContentType "application/json"
} catch {
    Write-Host "Status Code: $($_.Exception.Response.StatusCode.value__)" -ForegroundColor Red
    Get-ErrorResponse $_.Exception.Response | Format-List
}

# 9. DELETE existing product
Write-Host "`n=== Test 9: DELETE Product ID 1 ===" -ForegroundColor Cyan
Invoke-RestMethod -Uri "http://localhost:8080/products/1" -Method DELETE
Write-Host "Product deleted successfully (HTTP 204)" -ForegroundColor Green

# 10. DELETE non-existent product
Write-Host "`n=== Test 10: DELETE Product ID 999 (Not Found) ===" -ForegroundColor Cyan
try {
    Invoke-RestMethod -Uri "http://localhost:8080/products/999" -Method DELETE
} catch {
    Write-Host "Status Code: $($_.Exception.Response.StatusCode.value__)" -ForegroundColor Red
    Get-ErrorResponse $_.Exception.Response | Format-List
}

# Final verification
Write-Host "`n=== Final: GET All Products (Should be empty) ===" -ForegroundColor Cyan
Invoke-RestMethod -Uri "http://localhost:8080/products" -Method GET

Write-Host "`n✅ All tests completed!" -ForegroundColor Green
```

**Cara menjalankan:**
1. Copy script di atas
2. Save sebagai `test-all.ps1`
3. Jalankan: `.\test-all.ps1`

---

## 🛠️ **Alternative: Using cURL**

### **Test 3: CREATE Valid Product**
```bash
curl.exe -X POST http://localhost:8080/products -H "Content-Type: application/json" -d "{\"name\":\"Laptop ASUS\",\"quantity\":15,\"price\":15000000}"
```

### **Test 6: CREATE - Negative Price**
```bash
curl.exe -X POST http://localhost:8080/products -H "Content-Type: application/json" -d "{\"name\":\"Keyboard\",\"quantity\":30,\"price\":-850000}"
```

---

## 📊 **Using Thunder Client (VS Code Extension)**

1. Install extension **Thunder Client**
2. Create New Request untuk setiap test case:

**Example - Test 3 (CREATE Valid):**
- Method: `POST`
- URL: `http://localhost:8080/products`
- Headers: `Content-Type: application/json`
- Body (JSON):
  ```json
  {
    "name": "Laptop ASUS ROG",
    "quantity": 15,
    "price": 15000000
  }
  ```

---

## ✅ **Expected Results Summary**

| Test | Endpoint | Expected Status | Expected Message |
|------|----------|----------------|------------------|
| 1 | GET /products | 200 OK | Empty array `[]` |
| 2 | GET /products/999 | 404 Not Found | "Product not found with id: 999" |
| 3 | POST /products | 201 Created | Product object with ID |
| 4 | POST /products | 400 Bad Request | "Product name is required..." |
| 5 | POST /products | 400 Bad Request | "Product quantity cannot be negative" |
| 6 | POST /products | 400 Bad Request | "Product price cannot be negative" |
| 7 | PUT /products/1 | 200 OK | Updated product object |
| 8 | PUT /products/1 | 400 Bad Request | "Product quantity must be 0 or greater" |
| 9 | DELETE /products/1 | 204 No Content | (no body) |
| 10 | DELETE /products/999 | 404 Not Found | "Product not found with id: 999" |

---

## 🔍 **Troubleshooting**

### **Error: "Connection refused"**
- Pastikan aplikasi Spring Boot sudah running
- Cek port 8080 tidak digunakan aplikasi lain

### **Error: "JSON parse error"**
- Pastikan format JSON benar (double quotes untuk keys & string values)
- Escape tanda kutip dengan benar di PowerShell

### **Error tidak muncul message**
- Gunakan `try/catch` block di PowerShell
- Atau gunakan `$_.ErrorDetails.Message | ConvertFrom-Json`

---

## 📝 **Notes**

- Database H2 adalah in-memory, data hilang saat aplikasi restart
- Test harus dijalankan secara berurutan jika ada dependency (mis. Test 7 butuh product dari Test 3)
- ID product auto-increment, jadi sesuaikan ID jika sudah ada data sebelumnya

---

**Happy Testing! 🎯**
