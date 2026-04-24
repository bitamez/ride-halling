-- Schema definition
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE IF NOT EXISTS users (
  id uuid PRIMARY KEY DEFAULT uuid_generate_v4(),
  name text NOT NULL,
  email text UNIQUE NOT NULL,
  phone text,
  role text CHECK (role IN ('PASSENGER', 'DRIVER', 'ADMIN')),
  created_at timestamp DEFAULT now()
);

CREATE TABLE IF NOT EXISTS drivers (
  id uuid PRIMARY KEY DEFAULT uuid_generate_v4(),
  user_id uuid REFERENCES users(id) ON DELETE CASCADE,
  license_number text,
  is_available boolean DEFAULT true,
  rating numeric DEFAULT 5.0
);

CREATE TABLE IF NOT EXISTS vehicles (
  id uuid PRIMARY KEY DEFAULT uuid_generate_v4(),
  driver_id uuid REFERENCES drivers(id) ON DELETE CASCADE,
  plate_number text,
  model text,
  color text,
  capacity int
);

CREATE TABLE IF NOT EXISTS locations (
  id uuid PRIMARY KEY DEFAULT uuid_generate_v4(),
  latitude numeric,
  longitude numeric,
  address text
);

CREATE TABLE IF NOT EXISTS rides (
  id uuid PRIMARY KEY DEFAULT uuid_generate_v4(),
  passenger_id uuid REFERENCES users(id),
  driver_id uuid REFERENCES drivers(id),
  pickup_location_id uuid REFERENCES locations(id),
  dropoff_location_id uuid REFERENCES locations(id),
  status text CHECK (status IN ('REQUESTED','ACCEPTED','STARTED','COMPLETED','CANCELLED')),
  fare numeric,
  requested_at timestamp DEFAULT now(),
  started_at timestamp,
  completed_at timestamp
);

CREATE TABLE IF NOT EXISTS payments (
  id uuid PRIMARY KEY DEFAULT uuid_generate_v4(),
  ride_id uuid REFERENCES rides(id) ON DELETE CASCADE,
  amount numeric,
  payment_method text CHECK (payment_method IN ('CASH','CARD','WALLET')),
  status text CHECK (status IN ('PENDING','COMPLETED','FAILED')),
  paid_at timestamp
);

CREATE TABLE IF NOT EXISTS notifications (
  id uuid PRIMARY KEY DEFAULT uuid_generate_v4(),
  user_id uuid REFERENCES users(id) ON DELETE CASCADE,
  message text,
  type text,
  is_read boolean DEFAULT false,
  created_at timestamp DEFAULT now()
);

CREATE TABLE IF NOT EXISTS ratings (
  id uuid PRIMARY KEY DEFAULT uuid_generate_v4(),
  ride_id uuid REFERENCES rides(id) ON DELETE CASCADE,
  passenger_id uuid REFERENCES users(id),
  driver_id uuid REFERENCES drivers(id),
  rating int CHECK (rating BETWEEN 1 AND 5),
  comment text,
  created_at timestamp DEFAULT now()
);
