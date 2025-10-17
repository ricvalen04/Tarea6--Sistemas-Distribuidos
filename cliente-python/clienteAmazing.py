import requests, json

BASE = "http://localhost:8100/api/api/shop"

def health():
    r = requests.get(f"{BASE}/health")
    print(r.status_code, r.json())

def categories():
    r = requests.get(f"{BASE}/categories")
    print(r.status_code)
    for c in r.json():
        print("-", c.get('nombre'))

def offers():
    r = requests.get(f"{BASE}/products/offers")
    print(r.status_code)
    for p in r.json():
        print(p.get('sku'), p.get('nombre'), "USD", p.get('precio'))

def search(query):
    r = requests.get(f"{BASE}/products/search", params={'query': query})
    print(r.status_code)
    for p in r.json():
        print(p.get('sku'), p.get('nombre'), p.get('descripcion'))

def stock(sku):
    r = requests.get(f"{BASE}/products/stock", params={'sku': sku})
    print(r.status_code, r.json())

def shipping(cp, peso):
    r = requests.get(f"{BASE}/shipping", params={'cp': cp, 'peso': peso})
    print(r.status_code, r.json())

def create_order_example():
    order = {
        "clienteNombre": "Cliente Demo",
        "estado": "PENDIENTE",
        "items": [
            {"sku": "SKU-002", "nombre": "Smartphone X", "cantidad": 1, "precioUnitario": 999.99}
        ]
    }
    r = requests.post(f"{BASE}/orders", json=order)
    print("Status:", r.status_code)
    print(json.dumps(r.json(), indent=2, default=str))

if __name__ == '__main__':
    print("Health:"); health()
    print("\nCategorias:"); categories()
    print("\nOfertas:"); offers()
    print("\nBuscar 'Smart':"); search("Smart")
    print("\nStock SKU-002:"); stock("SKU-002")
    print("\nCalcular envio:"); shipping("12345", 2.5)
    print("\nCrear pedido de ejemplo:"); create_order_example()