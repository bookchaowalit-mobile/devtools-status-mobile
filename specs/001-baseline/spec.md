# SPEC-001 กฎของหน้าสถานะระบบ

เกณฑ์รับงานของสิ่งที่ใช้อยู่จริง เขียนย้อนหลัง 2026-12-31 จาก `PRODUCT.md` และการทดสอบที่มี ไม่ได้เพิ่มความต้องการใหม่

มีเฉพาะโมดูลกลาง `shared/` ยังไม่มีแอปที่ติดตั้งได้

## เกณฑ์รับงาน (acceptance criteria)

| ข้อ | ต้องเป็นจริง | พิสูจน์ด้วย |
|---|---|---|
| AC-01 | สถานะรวมมาจากส่วนที่แย่ที่สุด | `shared/src/commonTest/kotlin/com/bookchaowalit/status/StatusCalculatorTest.kt`: "overallIsWorstComponent" |
| AC-02 | เวลาที่ใช้งานได้นับเฉพาะเช็กในช่วงที่ถาม | `shared/src/commonTest/kotlin/com/bookchaowalit/status/StatusCalculatorTest.kt`: "uptimeCountsOnlyChecksInsideWindow" |
| AC-03 | มีช่วงที่ล่มแล้วไม่แสดง 100% | `shared/src/commonTest/kotlin/com/bookchaowalit/status/StatusEdgeCaseTest.kt`: "nearlyPerfectUptimeIsNeverShownAsHundredPercent" |
| AC-04 | วันที่ไม่มีข้อมูลแสดงเป็นช่องว่าง | `shared/src/commonTest/kotlin/com/bookchaowalit/status/StatusEdgeCaseTest.kt`: "dailyUptimeHasOneBarPerDayWithGapsAsNull" |
| AC-05 | ลำดับเหตุการณ์ถูกต้องแม้ข้อมูลเข้ามาสลับกัน | `shared/src/commonTest/kotlin/com/bookchaowalit/status/StatusEdgeCaseTest.kt`: "incidentTimelineIgnoresInputOrderAndReopening" |
| AC-06 | ค่าที่ผิดแสดงว่าไม่มีข้อมูล | `shared/src/commonTest/kotlin/com/bookchaowalit/status/StatusPass3Test.kt`: "invalidUptimeValuesShowNoData" |

## นอกขอบเขต

หน้าจอของ Android และ iOS ซึ่งยังไม่มี
