import express, { Request, Response } from 'express';
import { products } from '../data/products.js';

const router = express.Router();

// GET /api/v1/products
router.get('/products', (req: Request, res: Response) => {
    const { search, category } = req.query;
    let filteredProducts = [...products];

    if (search) {
        const query = search.toString().toLowerCase();
        filteredProducts = filteredProducts.filter(p => 
            p.name.toLowerCase().includes(query) || 
            p.description.toLowerCase().includes(query)
        );
    }

    if (category) {
        filteredProducts = filteredProducts.filter(p => 
            p.category.toLowerCase() === category.toString().toLowerCase()
        );
    }

    res.json(filteredProducts);
});

// GET /api/v1/products/:id
router.get('/products/:id', (req: Request, res: Response) => {
    const product = products.find(p => p.id === req.params.id);
    if (product) {
        res.json(product);
    } else {
        res.status(404).json({ message: "Product not found" });
    }
});

// POST /api/v1/orders
router.post('/orders', (req: Request, res: Response) => {
    console.log("New Order Received:", req.body);
    res.status(201).json({
        message: "Order placed successfully",
        orderId: Math.random().toString(36).substr(2, 9)
    });
});

export default router;
