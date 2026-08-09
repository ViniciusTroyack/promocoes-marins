CREATE TABLE offers (
  id UUID PRIMARY KEY,
  provider VARCHAR(40) NOT NULL,
  external_id VARCHAR(255) NOT NULL,
  title VARCHAR(500) NOT NULL,
  original_price NUMERIC(19,2) NOT NULL,
  current_price NUMERIC(19,2) NOT NULL,
  product_url VARCHAR(2048) NOT NULL,
  affiliate_url VARCHAR(2048) NOT NULL,
  image_url VARCHAR(2048),
  discovered_at TIMESTAMPTZ NOT NULL,
  CONSTRAINT uk_offer_provider_external UNIQUE(provider, external_id)
);
CREATE TABLE promotions (
  id UUID PRIMARY KEY,
  offer_id UUID NOT NULL UNIQUE REFERENCES offers(id),
  score INTEGER NOT NULL,
  status VARCHAR(20) NOT NULL,
  message TEXT,
  created_at TIMESTAMPTZ NOT NULL,
  published_at TIMESTAMPTZ
);
CREATE INDEX idx_promotions_status ON promotions(status);
CREATE INDEX idx_promotions_published_at ON promotions(published_at);
