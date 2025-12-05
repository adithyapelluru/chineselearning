# Chinese Learning App

A modern Android app for learning Chinese language with vocabulary, flashcards, and quizzes.

## Features

- **Vocabulary Lessons**: Browse and learn Chinese words with pinyin and English translations
- **Flashcards**: Interactive flashcards to practice vocabulary
- **Quizzes**: Test your knowledge with multiple-choice quizzes
- **Progress Tracking**: Track your learning progress and statistics
- **Categories**: Words organized by categories (Greetings, Pronouns, Food, etc.)
- **Levels**: Progressive difficulty levels

## Tech Stack

- **Kotlin** - Programming language
- **Jetpack Compose** - Modern UI toolkit
- **Room Database** - Local data persistence
- **MVVM Architecture** - Clean architecture pattern
- **Material 3** - Modern Material Design

## Getting Started

1. Clone the repository
2. Open in Android Studio
3. Build and run on an emulator or device (API 24+)

## App Structure

- `data/` - Database entities, DAOs, and database setup
- `ui/screens/` - Compose UI screens (Home, Lesson, Quiz, Flashcards)
- `ui/theme/` - App theming and colors
- `viewmodel/` - ViewModels for managing UI state

## HSK 1.0 (2024) Vocabulary

The app comes pre-loaded with **500 HSK 1.0 words** (new 2024 standard) organized into categories:
- **Numbers** - 一, 二, 三... 十, 百, 千, 万
- **Pronouns** - 我, 你, 他, 她, 它, 我们, 你们, 他们
- **Questions** - 什么, 谁, 哪, 哪儿, 怎么, 为什么, 多少
- **Verbs** - 是, 有, 在, 做, 去, 来, 看, 听, 说, 读, 写, 吃, 喝, 买, 卖, etc.
- **People** - 人, 家, 爸爸, 妈妈, 儿子, 女儿, 老师, 学生, 朋友, 医生
- **Time** - 时间, 年, 月, 日, 今天, 明天, 昨天, 上午, 中午, 下午, 晚上
- **Places** - 地方, 学校, 教室, 医院, 商店, 饭馆, 公司, 银行, 中国, 北京
- **Position** - 上, 下, 前, 后, 左, 右, 里, 外, 中间, 旁边
- **Things** - 东西, 书, 笔, 纸, 桌子, 椅子, 电脑, 电视, 电话, 手机, 衣服
- **Food** - 饭, 米饭, 面条, 菜, 肉, 鱼, 水果, 苹果, 水, 茶, 咖啡
- **Transport** - 车, 汽车, 出租车, 公共汽车, 火车, 飞机, 船, 自行车
- **Animals** - 猫, 狗, 鸟, 羊, 牛, 马
- **Adjectives** - 大, 小, 多, 少, 长, 短, 高, 矮, 新, 旧, 好, 坏, 快, 慢, 冷, 热
- **Body** - 身体, 头, 脸, 眼睛, 耳朵, 鼻子, 嘴, 手, 脚
- **Weather** - 天气, 晴天, 阴天, 雨, 雪, 风, 太阳, 月亮, 星星
- **Greetings** - 你好, 您好, 谢谢, 不客气, 对不起, 没关系, 再见, 请, 欢迎
- **Particles** - 不, 没, 很, 太, 都, 也, 还, 的, 了, 着, 过, 吗, 呢, 吧
- **Conjunctions** - 和, 跟, 或者, 但是, 可是, 因为, 所以, 如果
- **Measure Words** - 个, 只, 条, 张, 件, 双, 杯, 瓶, 碗
- **Language** - 汉语, 中文, 英语, 字, 词, 句子, 意思
- **Activities** - 运动, 足球, 篮球, 乒乓球, 羽毛球, 比赛
- **Work** - 事情, 问题, 办法, 开始, 结束, 完, 准备, 介绍
- **Shopping** - 买东西, 卖东西, 价格, 元, 毛, 分
- **Feelings** - 喜欢, 爱好, 兴趣, 生气, 担心, 害怕, 舒服, 疼, 饿, 渴
- **Common** - 岁, 次, 遍, 样子, 颜色, 声音, 笑, 哭, 唱, 跳, 洗, 休息, 睡, 醒, 病, 药

Each word includes:
- Chinese characters
- Pinyin pronunciation
- English translation
- Checkbox to track learning progress

## Future Enhancements

- Audio pronunciation
- Writing practice
- More vocabulary categories
- Spaced repetition algorithm
- User accounts and cloud sync
- Character stroke order animations
