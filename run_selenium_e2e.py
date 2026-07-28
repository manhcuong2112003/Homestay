from selenium import webdriver
from selenium.webdriver.chrome.service import Service
from webdriver_manager.chrome import ChromeDriverManager
from selenium.webdriver.common.by import By
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC
from selenium.webdriver.support.ui import Select
import time
import os
import random

def run_e2e():
    print("Starting Selenium E2E Testing...")
    
    # Create screenshots directory
    temp_screenshot_dir = r"C:\Users\Cuong\.gemini\antigravity-ide\brain\0c2402ae-89a3-4634-a0fb-220a775eafd2\scratch\screenshots"
    if not os.path.exists(temp_screenshot_dir):
        os.makedirs(temp_screenshot_dir)
        print("Created temp screenshot directory.")
        
    screenshot_dir = temp_screenshot_dir
        
    options = webdriver.ChromeOptions()
    options.add_argument("--headless")
    options.add_argument("--window-size=1920,1080")
    options.add_argument("--no-sandbox")
    options.add_argument("--disable-dev-shm-usage")
    
    driver = webdriver.Chrome(service=Service(ChromeDriverManager().install()), options=options)
    wait = WebDriverWait(driver, 15)
    
    try:
        # Step 1: Login as Admin
        print("Navigating to login page...")
        driver.get("http://localhost:8080/login")
        
        wait.until(EC.presence_of_element_located((By.NAME, "username")))
        username_input = driver.find_element(By.NAME, "username")
        password_input = driver.find_element(By.NAME, "password")
        driver.execute_script("arguments[0].value = 'admin';", username_input)
        driver.execute_script("arguments[0].value = 'password123';", password_input)
        
        print("Submitting login form as admin...")
        password_input.submit()
        
        # Verify landing on Dashboard
        wait.until(EC.url_contains("/admin"))
        print("Login successful. Saving Admin Dashboard screenshot...")
        driver.save_screenshot(os.path.join(screenshot_dir, "selenium_admin_dashboard.png"))
        
        # Step 2: Add a Staff Member
        print("Navigating to Add Staff page...")
        driver.get("http://localhost:8080/admin/staffs/new")
        
        wait.until(EC.presence_of_element_located((By.NAME, "username")))
        
        # Generate random suffix
        random_suffix = str(random.randint(100, 999))
        staff_username = f"qa_staff_{random_suffix}"
        staff_email = f"qa_staff_{random_suffix}@sanghomestay.vn"
        
        driver.find_element(By.NAME, "username").send_keys(staff_username)
        driver.find_element(By.NAME, "password").send_keys("password123")
        
        role_select = Select(driver.find_element(By.NAME, "roleName"))
        role_select.select_by_value("ROLE_STAFF")
        
        driver.find_element(By.NAME, "fullName").send_keys("QA Automated Staff")
        driver.find_element(By.NAME, "email").send_keys(staff_email)
        driver.find_element(By.NAME, "phone").send_keys("0912345678")
        
        print("Submitting add staff form...")
        driver.find_element(By.XPATH, "//form[contains(@action, '/admin/staffs/save')]//button[@type='submit']").click()
        
        # Verify redirect to Staff list
        wait.until(EC.presence_of_element_located((By.XPATH, f"//*[contains(text(), '{staff_username}')]")))
        print("Staff member created successfully. Saving Staff List screenshot...")
        driver.save_screenshot(os.path.join(screenshot_dir, "selenium_staff_list.png"))
        
        # Step 3: Add a New Room
        print("Navigating to Add Room page...")
        driver.get("http://localhost:8080/admin/rooms/new")
        wait.until(EC.presence_of_element_located((By.NAME, "roomNumber")))
        
        # Select Homestay containing "Serenity"
        homestay_select = Select(driver.find_element(By.NAME, "homestay.id"))
        selected_homestay = False
        for option in homestay_select.options:
            if "Serenity" in option.text:
                homestay_select.select_by_visible_text(option.text)
                selected_homestay = True
                print("Selected Homestay containing 'Serenity'")
                break
        if not selected_homestay:
            homestay_select.select_by_index(0)
            print("Serenity homestay option not found, defaulting to index 0.")
        
        room_number = f"QA-{random_suffix}"
        driver.find_element(By.NAME, "roomNumber").send_keys(room_number)
        
        # Select first Room Type
        room_type_select = Select(driver.find_element(By.NAME, "roomType.id"))
        room_type_select.select_by_index(0)
        
        driver.find_element(By.NAME, "name").send_keys("QA Auto Premium Room")
        driver.find_element(By.NAME, "pricePerNight").clear()
        driver.find_element(By.NAME, "pricePerNight").send_keys("1600000")
        
        driver.find_element(By.NAME, "capacity").clear()
        driver.find_element(By.NAME, "capacity").send_keys("2")
        
        driver.find_element(By.NAME, "imageUrl").send_keys("/images/rooms/room-dalat-1.jpg")
        driver.find_element(By.NAME, "description").send_keys("Test Room generated by Selenium automated QA test suite")
        
        print("Submitting Add Room form...")
        driver.find_element(By.XPATH, "//form[contains(@action, '/admin/rooms/save')]//button[@type='submit']").click()
        
        # Verify redirect to Room List
        wait.until(EC.presence_of_element_located((By.XPATH, f"//*[contains(text(), '{room_number}')]")))
        print("Room created successfully. Saving Room List screenshot...")
        driver.save_screenshot(os.path.join(screenshot_dir, "selenium_room_list.png"))
        
        # Step 4: Logout Admin
        print("Logging out admin...")
        # Since admin is on /admin/rooms page, we can click the logout button directly in the sidebar
        logout_btn = wait.until(EC.element_to_be_clickable((By.XPATH, "//form[contains(@action, '/logout')]//button")))
        driver.execute_script("arguments[0].click();", logout_btn)
        time.sleep(2)
        
        # Step 5: Login as Customer
        print("Logging in as customer...")
        driver.get("http://localhost:8080/login")
        wait.until(EC.presence_of_element_located((By.NAME, "username")))
        username_input = driver.find_element(By.NAME, "username")
        password_input = driver.find_element(By.NAME, "password")
        driver.execute_script("arguments[0].value = 'customer1';", username_input)
        driver.execute_script("arguments[0].value = 'password123';", password_input)
        
        password_input.submit()
        
        # Verify Customer Login (wait for profile dropdown or logout form)
        wait.until(EC.presence_of_element_located((By.XPATH, "//form[contains(@action, '/logout')]")))
        print("Customer login successful.")
        
        # Step 6: Go to the Homestay page to book
        print("Navigating to Homestays List...")
        driver.get("http://localhost:8080/homestays")
        wait.until(EC.presence_of_element_located((By.NAME, "keyword")))
        
        # Search for keyword "Serenity"
        print("Searching for Serenity Homestay...")
        keyword_input = wait.until(EC.presence_of_element_located((By.XPATH, "//form[contains(@action, '/homestays')]//input[@name='keyword']")))
        driver.execute_script("arguments[0].value = 'Serenity';", keyword_input)
        
        # Click Áp dụng filter button
        submit_btn = wait.until(EC.element_to_be_clickable((By.CLASS_NAME, "btn-gold-filter")))
        driver.execute_script("arguments[0].click();", submit_btn)
        
        # Wait for url to change and contain keyword
        wait.until(EC.url_contains("keyword=Serenity"))
        print("Search submitted. Waiting for page reload...")
        
        # Click details page
        wait.until(EC.presence_of_element_located((By.XPATH, "//*[contains(text(), 'Serenity')]")))
        print("Clicking details of Serenity Homestay...")
        detail_link = wait.until(EC.element_to_be_clickable((By.XPATH, "//h5[contains(text(), 'Serenity')]/..//a[contains(text(), 'Chi tiết') or contains(text(), 'Chi Tiết')]")))
        driver.execute_script("arguments[0].click();", detail_link)
        
        # Wait for url to change to details
        wait.until(EC.url_contains("/homestays/sang-"))
        
        # On Details page
        wait.until(EC.presence_of_element_located((By.XPATH, "//*[contains(text(), 'QA Auto Premium Room')]")))
        print("Detail page loaded. Found QA Room. Clicking booking button...")
        
        # Find booking modal button for our room
        booking_btn = wait.until(EC.element_to_be_clickable((By.XPATH, "//h5[contains(text(), 'QA Auto Premium Room')]/ancestor::div[contains(@class, 'border')]//button")))
        # Get target modal id
        target_modal_id = booking_btn.get_attribute("data-bs-target").replace("#", "")
        print(f"Opening booking modal for QA room: {target_modal_id}")
        driver.execute_script("arguments[0].click();", booking_btn)
        time.sleep(1) # wait modal open animation
        
        # Scope form elements to this specific modal
        form_xpath = f"//div[@id='{target_modal_id}']//form"
        
        # Fill Booking Form inside Modal
        print("Filling booking form details...")
        check_in_input = driver.find_element(By.XPATH, f"{form_xpath}//input[@name='checkInDate']")
        check_out_input = driver.find_element(By.XPATH, f"{form_xpath}//input[@name='checkOutDate']")
        driver.execute_script("arguments[0].value = '2026-08-15';", check_in_input)
        driver.execute_script("arguments[0].value = '2026-08-17';", check_out_input)
        
        customer_name_input = driver.find_element(By.XPATH, f"{form_xpath}//input[@name='customerName']")
        driver.execute_script("arguments[0].value = 'QA Customer Test';", customer_name_input)
        
        customer_email_input = driver.find_element(By.XPATH, f"{form_xpath}//input[@name='customerEmail']")
        driver.execute_script("arguments[0].value = 'qa_customer@gmail.com';", customer_email_input)
        
        customer_phone_input = driver.find_element(By.XPATH, f"{form_xpath}//input[@name='customerPhone']")
        driver.execute_script("arguments[0].value = '0912121212';", customer_phone_input)
        
        special_requests_input = driver.find_element(By.XPATH, f"{form_xpath}//textarea[@name='specialRequests']")
        driver.execute_script("arguments[0].value = 'High floor please, E2E Selenium Test.';", special_requests_input)
        
        # Submit booking
        print("Submitting booking order...")
        submit_booking_btn = driver.find_element(By.XPATH, f"{form_xpath}//button[@type='submit']")
        driver.execute_script("arguments[0].click();", submit_booking_btn)
        
        # Step 7: Redirected to Payment page
        wait.until(EC.url_contains("/bookings/pay/"))
        print("Booking order placed. Saving Payment Page screenshot...")
        driver.save_screenshot(os.path.join(screenshot_dir, "selenium_payment_page.png"))
        
        # Click process payment
        print("Confirming payment simulation...")
        pay_btn = wait.until(EC.element_to_be_clickable((By.XPATH, "//form[contains(@action, '/bookings/pay/process')]//button[@type='submit']")))
        driver.execute_script("arguments[0].click();", pay_btn)
        
        # Redirected to Invoice
        wait.until(EC.url_contains("/bookings/invoice/"))
        print("Payment completed. Landing on Invoice Page. Saving screenshot...")
        driver.save_screenshot(os.path.join(screenshot_dir, "selenium_invoice_page.png"))
        
        # Step 8: Login back as Admin to verify Booking log
        print("Logging out customer...")
        driver.get("http://localhost:8080/")
        dropdown = wait.until(EC.element_to_be_clickable((By.CLASS_NAME, "dropdown-toggle")))
        driver.execute_script("arguments[0].click();", dropdown)
        time.sleep(1)
        logout_btn = wait.until(EC.element_to_be_clickable((By.XPATH, "//form[contains(@action, '/logout')]//button")))
        driver.execute_script("arguments[0].click();", logout_btn)
        time.sleep(2)
        
        print("Logging in back as admin...")
        driver.get("http://localhost:8080/login")
        wait.until(EC.presence_of_element_located((By.NAME, "username")))
        username_input = driver.find_element(By.NAME, "username")
        password_input = driver.find_element(By.NAME, "password")
        driver.execute_script("arguments[0].value = 'admin';", username_input)
        driver.execute_script("arguments[0].value = 'password123';", password_input)
        
        password_input.submit()
        
        # Wait for login to complete and dashboard to load
        wait.until(EC.url_contains("/admin"))
        
        print("Checking bookings management log...")
        driver.get("http://localhost:8080/admin/bookings")
        wait.until(EC.presence_of_element_located((By.XPATH, "//*[contains(text(), 'QA Customer Test')]")))
        print("Booking successfully logged and verified in admin database. Saving Bookings log screenshot...")
        driver.save_screenshot(os.path.join(screenshot_dir, "selenium_bookings_list.png"))
        
        print("Selenium E2E Test Suite successfully completed!")
        
    except Exception as e:
        print(f"ERROR: Selenium test failed: {str(e)}")
        try:
            print(f"Current URL: {driver.current_url}")
            # Print page source encoded in utf-8 to ignore charmap errors
            print("Page Source Preview (first 2000 chars):")
            print(driver.page_source[:2000].encode('ascii', 'ignore').decode('ascii'))
        except Exception as ex:
            print(f"Could not retrieve page details: {str(ex)}")
        driver.save_screenshot(os.path.join(screenshot_dir, "selenium_failure.png"))
        raise e
    finally:
        driver.quit()
        # Copy screenshots to workspace to avoid DevTools restart loop
        dest_dir = r"e:\trong nhà\DATN_homestay\test-report\screenshots"
        if not os.path.exists(dest_dir):
            os.makedirs(dest_dir)
        import shutil
        for file_name in os.listdir(temp_screenshot_dir):
            shutil.copy(os.path.join(temp_screenshot_dir, file_name), os.path.join(dest_dir, file_name))
        print("Copied screenshots to workspace successfully.")

if __name__ == "__main__":
    run_e2e()
