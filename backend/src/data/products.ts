export interface Product {
    id: string;
    name: string;
    description: string;
    price: number;
    imageUrl: string;
    category: string;
    rating: number;
}

export const products: Product[] = [
    {
        id: "1",
        name: "Premium Nike Shoes",
        description: "High quality running shoes designed for maximum performance.",
        price: 5999.0,
        imageUrl: "https://picsum.photos/400/400?sig=1",
        category: "Footwear",
        rating: 4.5
    },
    {
        id: "2",
        name: "Apple Watch Series 9",
        description: "The latest smart watch with advanced health features.",
        price: 45000.0,
        imageUrl: "https://picsum.photos/400/400?sig=2",
        category: "Electronics",
        rating: 4.8
    },
    {
        id: "3",
        name: "Leather Jacket",
        description: "Pure leather vintage jacket for a classic look.",
        price: 8999.0,
        imageUrl: "https://picsum.photos/400/400?sig=3",
        category: "Fashion",
        rating: 4.3
    },
    {
        id: "4",
        name: "Sony WH-1000XM5",
        description: "Industry leading noise cancelling headphones.",
        price: 29999.0,
        imageUrl: "https://picsum.photos/400/400?sig=4",
        category: "Audio",
        rating: 4.9
    },
    {
        id: "5",
        name: "Samsung S24 Ultra",
        description: "The ultimate flagship AI phone with S-Pen.",
        price: 124999.0,
        imageUrl: "https://picsum.photos/400/400?sig=5",
        category: "Mobile",
        rating: 4.7
    },
    {
        id: "6",
        name: "Levi's 501 Jeans",
        description: "Classic denim jeans that never go out of style.",
        price: 4500.0,
        imageUrl: "https://picsum.photos/400/400?sig=6",
        category: "Fashion",
        rating: 4.2
    }
];
