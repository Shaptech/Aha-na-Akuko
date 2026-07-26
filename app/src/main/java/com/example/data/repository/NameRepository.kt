package com.example.data.repository

import com.example.data.local.NameDao
import com.example.data.model.IgboName
import kotlinx.coroutines.flow.Flow

class NameRepository(private val nameDao: NameDao) {

    val allNames: Flow<List<IgboName>> = nameDao.getAllNames()
    val favoriteNames: Flow<List<IgboName>> = nameDao.getFavoriteNames()
    val nameOfDay: Flow<IgboName?> = nameDao.getNameOfDay()

    fun searchNames(query: String): Flow<List<IgboName>> = nameDao.searchNames(query)

    suspend fun toggleFavorite(id: String, currentStatus: Boolean) {
        nameDao.updateFavoriteStatus(id, !currentStatus)
    }

    suspend fun populateInitialDataIfEmpty() {
        if (nameDao.getNamesCount() == 0) {
            val initialNames = listOf(
                IgboName(
                    id = "chidera",
                    name = "Chidera",
                    pronunciation = "Chee-deh-rah",
                    literalMeaning = "God has written",
                    culturalStory = "A name expressing divine destiny and unshakeable hope. What God has written concerning a person cannot be altered by human hands. Popularly given to both boys and girls across West Africa.",
                    gender = "Unisex",
                    category = "Spiritual",
                    isNameOfDay = true,
                    isFavorite = true,
                    region = "General Igboland",
                    proverbOrContext = "Ihe Chi dere, O gaghị ehichapụ — 'What God has written cannot be erased.'",
                    bibleVerse = "Jeremiah 1:5 — 'Before I formed you in the womb I knew you; before you were born I set you apart.'",
                    language = "Igbo",
                    relatedNames = "Chideraa, Dera, Derah, Chideram"
                ),
                IgboName(
                    id = "amaka",
                    name = "Amaka",
                    pronunciation = "Ah-mah-kah",
                    literalMeaning = "Beautiful and Splendid",
                    culturalStory = "Derived from 'Chiamaka' or 'Nneamaka'. Celebrates the intrinsic beauty of life, virtue, and character in Igbo family culture.",
                    gender = "Female",
                    category = "Joy",
                    isNameOfDay = false,
                    isFavorite = true,
                    region = "Anambra / Imo",
                    proverbOrContext = "Mma nwayọọ ka mma — 'Inner beauty and gentle grace surpass outward adornment.'",
                    bibleVerse = "Psalm 139:14 — 'I praise you because I am fearfully and wonderfully made.'",
                    language = "Igbo",
                    relatedNames = "Chiamaka, Nneamaka, Amakite"
                ),
                IgboName(
                    id = "ifeanyi",
                    name = "Ifeanyi",
                    pronunciation = "Ee-fahy-nee",
                    literalMeaning = "Nothing is impossible with God",
                    culturalStory = "Full name 'Ifeanyichukwu'. Bestowed during times of unexpected breakthroughs and triumph over daunting challenges.",
                    gender = "Male",
                    category = "Spiritual",
                    isNameOfDay = false,
                    isFavorite = false,
                    region = "General Igboland",
                    proverbOrContext = "Ife anyị Chukwu — 'No burden is too heavy for the Almighty.'",
                    bibleVerse = "Luke 1:37 — 'For no word from God will ever fail.'",
                    language = "Igbo",
                    relatedNames = "Ifeanyichukwu, Ify, Feanyi"
                ),
                IgboName(
                    id = "nkechi",
                    name = "Nkechi",
                    pronunciation = "N-keh-chee",
                    literalMeaning = "What God has given / Belonging to God",
                    culturalStory = "Full form 'Nkechinyere'. Expresses deep maternal gratitude for the gift of a child, declaring the child a treasured divine blessing.",
                    gender = "Female",
                    category = "Gratitude",
                    isNameOfDay = false,
                    isFavorite = false,
                    region = "Abia / Imo / Enugu",
                    proverbOrContext = "Ihe Chukwu nyere, mmadu apụghị ịnapụ — 'What God bestows, no human can takeaway.'",
                    bibleVerse = "James 1:17 — 'Every good and perfect gift is from above.'",
                    language = "Igbo",
                    relatedNames = "Nkechinyere, Kechi, Kiki"
                ),
                IgboName(
                    id = "kamsiyochukwu",
                    name = "Kamsiyochukwu",
                    pronunciation = "Kahm-see-yoh-choo-koo",
                    literalMeaning = "How I asked God, so He granted me",
                    culturalStory = "In Igbo tradition, names ending in '-chukwu' or '-chi' honor the divine source of life. Kamsiyochukwu is given to a child born after persistent prayer or long-awaited hope.",
                    gender = "Unisex",
                    category = "Gratitude",
                    isNameOfDay = false,
                    isFavorite = true,
                    region = "Anambra / Enugu",
                    proverbOrContext = "Aha na-anọchi anya ekpere — 'A name stands as a living prayer.'",
                    bibleVerse = "1 Samuel 1:27 — 'I prayed for this child, and the Lord has granted me what I asked of Him.'",
                    language = "Igbo",
                    relatedNames = "Kamsi, Kamsiyo, Kamsoo"
                ),
                IgboName(
                    id = "chinedu",
                    name = "Chinedu",
                    pronunciation = "Chee-nay-doo",
                    literalMeaning = "God leads and guides",
                    culturalStory = "An uplifting name testifying to divine direction through life's uncertainties. Parents bestow Chinedu as a declaration that the child's life journey is safeguarded by God.",
                    gender = "Male",
                    category = "Guidance",
                    isNameOfDay = false,
                    isFavorite = false,
                    region = "General Igboland",
                    proverbOrContext = "Onye Chi ya na-edu na-aga n'atụghị egwu — 'Whomever God guides walks without fear.'",
                    bibleVerse = "Proverbs 3:5-6 — 'Trust in the Lord with all your heart... and He will make your paths straight.'",
                    language = "Igbo",
                    relatedNames = "Chinedum, Edu, Nedum"
                ),
                IgboName(
                    id = "amarachi",
                    name = "Amarachi",
                    pronunciation = "Ah-mah-rah-chee",
                    literalMeaning = "The Grace and Favor of God",
                    culturalStory = "Grace (Amara) is one of the most cherished attributes in Igbo ontology. Amarachi celebrates unmerited divine blessing.",
                    gender = "Female",
                    category = "Spiritual",
                    isNameOfDay = false,
                    isFavorite = true,
                    region = "Imo / Abia",
                    proverbOrContext = "Amara Chi ka ihe niile — 'God's grace surpasses all things.'",
                    bibleVerse = "2 Corinthians 12:9 — 'My grace is sufficient for you, for my power is made perfect in weakness.'",
                    language = "Igbo",
                    relatedNames = "Amara, Amarachukwu, Amy"
                ),
                IgboName(
                    id = "olisaemeka",
                    name = "Olisaemeka",
                    pronunciation = "Oh-lee-sah-eh-meh-kah",
                    literalMeaning = "God (Olisa) has done great things",
                    culturalStory = "Olisa is an ancient title for the Supreme Creator (Chukwu). This name is an expression of deep community thanksgiving during child dedication ceremonies.",
                    gender = "Male",
                    category = "Gratitude",
                    isNameOfDay = false,
                    isFavorite = false,
                    region = "Anambra North / Delta Igbo",
                    proverbOrContext = "Ekele ma nke emere, e mee ozo — 'When gratitude is given for good done, more blessings follow.'",
                    bibleVerse = "Psalm 126:3 — 'The Lord has done great things for us, and we are filled with joy.'",
                    language = "Igbo",
                    relatedNames = "Emeka, Chukwuemeka, Olisa"
                ),
                IgboName(
                    id = "nneka",
                    name = "Nneka",
                    pronunciation = "N-nay-kah",
                    literalMeaning = "Mother is supreme and great",
                    culturalStory = "Made famous globally by Chinua Achebe's 'Things Fall Apart', Nneka highlights the revered maternal sanctuary in Igbo philosophy.",
                    gender = "Female",
                    category = "Royalty",
                    isNameOfDay = false,
                    isFavorite = true,
                    region = "General Igboland",
                    proverbOrContext = "Nne bụ akụ — 'Mother is wealth and refuge.'",
                    bibleVerse = "Proverbs 31:28 — 'Her children arise and call her blessed; her husband also, and he praises her.'",
                    language = "Igbo",
                    relatedNames = "Nneamaka, Nne-ora, Nnekita"
                ),
                IgboName(
                    id = "adebayo",
                    name = "Adebayo",
                    pronunciation = "Ah-deh-bah-yoh",
                    literalMeaning = "The crown meets joy",
                    culturalStory = "A beloved Yoruba name celebrating royal lineage and joyous celebration upon the birth of a child.",
                    gender = "Male",
                    category = "Royalty",
                    isNameOfDay = false,
                    isFavorite = false,
                    region = "Yorubaland (Western Nigeria)",
                    proverbOrContext = "Ade wa lori wa — 'The crown rests upon our head.'",
                    bibleVerse = "Psalm 21:3 — 'You set a crown of fine gold on his head.'",
                    language = "Yoruba",
                    relatedNames = "Bayo, Ade, Adedayo"
                ),
                IgboName(
                    id = "danladi",
                    name = "Danladi",
                    pronunciation = "Dahn-lah-dee",
                    literalMeaning = "Born on a Sunday",
                    culturalStory = "A traditional Hausa day name given to boys born on Sunday, reflecting the peaceful quietude of the day.",
                    gender = "Male",
                    category = "Joy",
                    isNameOfDay = false,
                    isFavorite = false,
                    region = "Northern Nigeria (Hausaland)",
                    proverbOrContext = "Barka da Dadi — 'Blessings of delight and rest.'",
                    bibleVerse = "Psalm 118:24 — 'This is the day the Lord has made; let us rejoice and be glad in it.'",
                    language = "Hausa",
                    relatedNames = "Ladi, Danlad, Ladiye"
                )
            )
            nameDao.insertNames(initialNames)
        }
    }
}
