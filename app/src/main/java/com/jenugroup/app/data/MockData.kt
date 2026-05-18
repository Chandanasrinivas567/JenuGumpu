package com.jenugroup.app.data

import com.jenugroup.app.data.remote.Product

object MockData {
    val mockProducts = listOf(
        Product("1", "Acacia Honey", "Pure, light, and sweet. Harvested from the acacia forests, it has a delicate floral taste and stays liquid longer due to high fructose content. Perfect for sweetening tea or baking.", 450.0, "acacia", 4.8, true),
        Product("2", "Coffee Blossom", "Rich, dark, and aromatic. Sourced directly from the coffee estates of Coorg, this honey boasts a deep, intense flavor with subtle hints of coffee and chocolate.", 550.0, "coffee", 4.7, true),
        Product("3", "Jamun Honey", "Slightly bitter, incredibly healthy. Collected during the jamun blooming season, it is prized for its low glycemic index and potential benefits for diabetics.", 600.0, "jamun", 4.9, true),
        Product("4", "Tulsi Honey", "Herbal and refreshing. Infused with the natural goodness of holy basil, this honey is a powerful immunity booster with a distinct herbal aroma.", 500.0, "tulsi", 4.6, true),
        Product("5", "Wildflower Honey", "Multi-floral natural sweetness. A rich blend of nectar collected from various wildflowers in the Western Ghats, offering a robust and complex flavor profile.", 400.0, "wildflower", 4.5, true),
        Product("6", "Eucalyptus Honey", "Sourced from eucalyptus plantations, known for its distinct herbal flavor, rich amber color, and immense respiratory benefits.", 480.0, "eucalyptus", 4.6, true),
        Product("7", "Litchi Honey", "Light, sweet, and fruity. Harvested from litchi orchards during spring, it carries the delightful natural essence of the litchi fruit.", 420.0, "litchi", 4.8, true),
        Product("8", "Mustard Honey", "A rustic, creamy, and opaque crystallized honey with a warming flavor, traditionally harvested from bright yellow mustard fields.", 380.0, "mustard", 4.4, true)
    )
}
