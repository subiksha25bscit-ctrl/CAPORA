package com.capora.app.data.repository

import com.capora.app.data.model.LegalTopic
import com.capora.app.data.model.QuizQuestion

object LegalContentRepository {

    val legalTopics: List<LegalTopic> = listOf(
        LegalTopic(
            id = "indian_constitution",
            title = "The Indian Constitution",
            category = "Constitutional Law",
            summary = "The Constitution of India is the supreme law of the country. Adopted on 26 November 1949 and effective from 26 January 1950, it guides how the nation is governed and protects every citizen's rights.",
            keyPoints = listOf(
                "Importance: Defines the powers of government, limits abuse of power, and ensures justice, liberty, equality, and fraternity.",
                "World's Longest Written Constitution: Contains detailed provisions for both the Union and State governments.",
                "Sovereign, Socialist, Secular, Democratic, Republic: Core values stated in the Preamble.",
                "Parliamentary System: The executive (Prime Minister & Cabinet) is accountable to the elected Parliament.",
                "Federal Structure with Unitary Bias: Divides powers between the Centre and States, while keeping national unity strong.",
                "Independent Judiciary: The Supreme Court and High Courts protect the Constitution and uphold the rule of law.",
                "Single Citizenship & Universal Adult Franchise: Every Indian citizen aged 18+ has an equal right to vote."
            )
        ),
        LegalTopic(
            id = "fundamental_rights",
            title = "Fundamental Rights (India)",
            category = "Constitutional Law",
            summary = "Part III (Articles 12–35) of the Indian Constitution guarantees six Fundamental Rights to protect equality, freedom, dignity, and justice for every citizen.",
            keyPoints = listOf(
                "Right to Equality (Articles 14–18): Everyone is equal before the law, with no discrimination on religion, race, caste, sex, or place of birth.",
                "Right to Freedom (Articles 19–22): Includes freedom of speech, peaceful assembly, movement, residence, profession, and protection of life and personal liberty.",
                "Right against Exploitation (Articles 23–24): Bans human trafficking, forced labor, and child labor in hazardous jobs.",
                "Right to Freedom of Religion (Articles 25–28): Guarantees freedom of conscience and the right to practice, profess, and propagate any religion.",
                "Cultural and Educational Rights (Articles 29–30): Protects the language, script, and culture of minorities and their right to run educational institutions.",
                "Right to Constitutional Remedies (Article 32): Allows citizens to directly approach the Supreme Court (and High Courts under Article 226) if their rights are violated."
            )
        ),
        LegalTopic(
            id = "fundamental_duties",
            title = "Fundamental Duties (India)",
            category = "Constitutional Law",
            summary = "Part IVA (Article 51A) of the Indian Constitution lists 11 Fundamental Duties that remind citizens of their moral and civic responsibilities.",
            keyPoints = listOf(
                "Respect the Constitution, National Flag, and National Anthem.",
                "Cherish and follow the noble ideals of India's freedom struggle.",
                "Uphold and protect the sovereignty, unity, and integrity of India.",
                "Defend the country and render national service when called upon.",
                "Promote harmony, brotherhood, and dignity of women across all communities.",
                "Value and preserve India's rich cultural heritage.",
                "Protect and improve the natural environment, forests, lakes, rivers, and wildlife.",
                "Develop scientific temper, humanism, and the spirit of inquiry and reform.",
                "Safeguard public property and avoid violence.",
                "Strive toward excellence in all spheres of individual and collective activity.",
                "Ensure opportunities for education for children aged 6 to 14 years (added by the 86th Amendment)."
            )
        ),
        LegalTopic(
            id = "consumer_rights",
            title = "Consumer Rights & Protection",
            category = "Consumer Law",
            summary = "Under the Consumer Protection Act, 2019, buyers are protected from unfair trade practices, defective goods, and misleading advertisements.",
            keyPoints = listOf(
                "6 Core Consumer Rights: Right to Safety, Right to be Informed, Right to Choose, Right to be Heard, Right to Seek Redressal, and Right to Consumer Education.",
                "Consumer Responsibilities: Check expiry dates, MRP, and quality marks (ISI, Agmark, Hallmark) before buying.",
                "Keep Proof of Purchase: Always collect and save bills, receipts, warranties, and online order confirmations.",
                "Avoid Misleading Claims: Report fake discounts, adulterated goods, or hidden service charges.",
                "Where to Complain: Approach District, State, or National Consumer Commissions for speedy redressal.",
                "National Consumer Helpline (1915): A toll-free helpline and online portal to register consumer grievances."
            )
        ),
        LegalTopic(
            id = "cyber_law",
            title = "Cyber Crime & Online Safety",
            category = "Cyber Law",
            summary = "Cybercrime includes online fraud, hacking, identity theft, phishing, and cyberbullying. Knowing basic cyber safety helps protect your data and money.",
            keyPoints = listOf(
                "Common Online Frauds: Fake KYC calls, phishing links, UPI/OTP scams, lottery traps, and job frauds.",
                "Never Share Sensitive Data: Banks and police never ask for your OTP, PIN, CVV, or password over a call or message.",
                "Stay Safe Online: Use strong unique passwords, enable two-factor authentication (2FA), and avoid suspicious links.",
                "Preserve Evidence: Take screenshots of chats, scammer numbers, URLs, and transaction IDs immediately.",
                "IT Act Protections: Unauthorized access, identity theft, and online harassment are punishable offenses under the Information Technology Act, 2000.",
                "Report Cybercrime Quickly: Call the National Cyber Crime Helpline **1930** for financial fraud or file a complaint at cybercrime.gov.in."
            )
        ),
        LegalTopic(
            id = "workplace_rights",
            title = "Workplace & Labor Rights",
            category = "Labor Law",
            summary = "Essential protections governing fair wages, safe working conditions, and anti-harassment policies.",
            keyPoints = listOf(
                "Right to a written employment agreement stating terms clearly",
                "Protection against workplace harassment and discrimination",
                "Entitlement to safe working conditions and fair compensation",
                "Awareness of internal grievance and escalation channels"
            )
        ),
        LegalTopic(
            id = "road_safety",
            title = "Traffic & Road Safety Laws",
            category = "Civic Law",
            summary = "Basic rules that keep drivers, passengers, and pedestrians safe on public roads.",
            keyPoints = listOf(
                "Always carry a valid driving license, vehicle registration, and insurance",
                "Wear helmets on two-wheelers and seatbelts in cars at all times",
                "Never use a mobile phone or drive under the influence of alcohol",
                "Help accident victims and call emergency services immediately"
            )
        ),
        LegalTopic(
            id = "right_to_information",
            title = "Right to Information (RTI)",
            category = "Public Law",
            summary = "The right of citizens to ask government offices for public records and updates in a simple way.",
            keyPoints = listOf(
                "You can request copies of public documents and government decisions",
                "Promotes transparency and reduces corruption in public services",
                "Submit a clear, short written application to the concerned officer",
                "Public authorities are generally required to reply within a fixed time limit"
            )
        ),
        LegalTopic(
            id = "womens_rights",
            title = "Women's Rights & Protections",
            category = "Women's Rights",
            summary = "The Indian Constitution and special laws guarantee equality, dignity, safety, and equal opportunity for women at home, work, and in public life.",
            keyPoints = listOf(
                "Right to Equality (Articles 14 & 15): Prohibits discrimination on the basis of sex.",
                "Protection Against Domestic Violence: Protects women from physical, emotional, verbal, and economic abuse inside the home.",
                "Safe Workplace (POSH Act, 2013): Protects women against sexual harassment at the workplace through Internal Complaints Committees.",
                "Equal Pay & Maternity Benefits: Entitles women to equal wages for equal work and paid maternity leave.",
                "Property & Inheritance Rights: Equal right to inherit ancestral and self-acquired family property.",
                "Free Legal Aid & Helplines: Women can access free legal aid and call emergency helplines (181 / 112) for immediate support."
            )
        ),
        LegalTopic(
            id = "child_rights",
            title = "Child Rights & Protection",
            category = "Child Rights",
            summary = "Indian law safeguards every child's right to survival, education, dignity, and protection from abuse, neglect, and exploitation.",
            keyPoints = listOf(
                "Right to Education (Article 21A & RTE Act, 2009): Free and compulsory education for all children aged 6 to 14 years.",
                "Protection Against Child Labor (Article 24): Prohibits employing children below 14 years in factories, mines, or hazardous work.",
                "Protection from Abuse (POCSO Act, 2012): Provides strict legal protection for children against sexual offences and ensures child-friendly reporting.",
                "Juvenile Justice Act: Focuses on care, protection, and rehabilitation for children in need or in conflict with the law.",
                "Child Marriage Prohibition: Sets legal minimum age for marriage to protect children's health, safety, and education.",
                "Child Helpline (1098): A 24/7 toll-free emergency helpline for any child needing immediate care or rescue."
            )
        )
    )

    val quizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = 1,
            category = "Indian Constitution",
            question = "On which date did the Constitution of India come into effect?",
            options = listOf(
                "15 August 1947",
                "26 November 1949",
                "26 January 1950",
                "2 October 1950"
            ),
            correctOptionIndex = 2,
            explanation = "The Constitution of India was adopted on 26 November 1949 and came into effect on 26 January 1950."
        ),
        QuizQuestion(
            id = 2,
            category = "Fundamental Rights",
            question = "Which Article of the Indian Constitution provides the Right to Constitutional Remedies?",
            options = listOf(
                "Article 14",
                "Article 19",
                "Article 21",
                "Article 32"
            ),
            correctOptionIndex = 3,
            explanation = "Article 32 allows citizens to directly approach the Supreme Court if their Fundamental Rights are violated."
        ),
        QuizQuestion(
            id = 3,
            category = "Women Rights",
            question = "Which Act protects women against sexual harassment at the workplace in India?",
            options = listOf(
                "RTI Act, 2005",
                "POSH Act, 2013",
                "Consumer Protection Act, 2019",
                "IT Act, 2000"
            ),
            correctOptionIndex = 1,
            explanation = "The Sexual Harassment of Women at Workplace (Prevention, Prohibition and Redressal) Act, 2013 (POSH Act) safeguards women at work."
        ),
        QuizQuestion(
            id = 4,
            category = "Child Rights",
            question = "What is the 24/7 toll-free emergency helpline number for children in India?",
            options = listOf(
                "1098",
                "181",
                "1915",
                "1930"
            ),
            correctOptionIndex = 0,
            explanation = "Childline 1098 is India's 24/7 toll-free emergency helpline for children in need of care and protection."
        ),
        QuizQuestion(
            id = 5,
            category = "Consumer Rights",
            question = "What is the most important document to keep when filing a complaint for a defective product?",
            options = listOf(
                "Store brochure",
                "Social media post",
                "Purchase receipt or invoice",
                "Shipping box only"
            ),
            correctOptionIndex = 2,
            explanation = "A purchase receipt or invoice serves as primary proof of the transaction, date, price, and seller."
        ),
        QuizQuestion(
            id = 6,
            category = "Cyber Safety",
            question = "Which helpline number should you call immediately in India for online financial fraud?",
            options = listOf(
                "1098",
                "181",
                "1915",
                "1930"
            ),
            correctOptionIndex = 3,
            explanation = "Call 1930 immediately or report on cybercrime.gov.in to help freeze fraudulent online transactions."
        )
    )
}
