DO $$
BEGIN
  FOR i IN 1..100 LOOP
    INSERT INTO pois (
      name, category, sub_category, description, url, email, phone_number, address, longitude, latitude, opening_hours
    ) VALUES (
      'Place #' || i,
      CASE
        WHEN i % 5 = 0 THEN 'Recreation'
        WHEN i % 5 = 1 THEN 'Restaurant'
        WHEN i % 5 = 2 THEN 'Shopping'
        WHEN i % 5 = 3 THEN 'Culture'
        ELSE 'Wellness'
      END,
      CASE
        WHEN i % 3 = 0 THEN 'Park'
        WHEN i % 3 = 1 THEN 'Cafe'
        ELSE 'Museum'
      END,
      'Description for place #' || i,
      'http://place' || i || '.example.com',
      'contact' || i || '@example.com',
      '+1-555-100-' || LPAD(i::text, 4, '0'),
      i || ' Main Street, Cityville',
      -73.9 + random() * 0.1,
      40.7 + random() * 0.1,
      'Mon-Fri: 8 AM - 6 PM'
    );
  END LOOP;
END $$;
