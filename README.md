# Ami_log
編み物作品を記録、管理ができるアプリ

## アプリケーションの概要
Ami_logは編み物作品の情報を記録、管理できるWebアプリケーションです。
作品の写真や、作品名、使用毛糸、色番、ロット、針の種類、号数、製作状況、メモなどを登録できます。
過去に作った作品の振り返りや次の作品作り、作成中の作品の覚え書きに活かせることを目的としています。

## 開発した背景
もう一度同じものが作りたかったりする時や、作成中にロットや色番号、編み方などが知りたくなったりすることがありました。
そこで作品の情報をまとめて記録し、いつでも振り返りができるアプリを作りたいと思い、Ami_logを開発しました。

## 工夫した点、苦労した点
### 工夫した点
・作品の写真を登録できるようにし、一覧画面から作品を見つけやすくしました。
・スマホでも使いやすいように画面幅に合わせたレイアウトになるようにしました。
・編み物の記録がメインなので作品が目立つようシンプルで落ち着いた色合いになるように意識しました。

### 苦労した点
・フロントエンドとバックエンドを連携して作品情報の登録や編集などをうまく実装するのが難しかった。
・どこになにを渡すか、がなかなか難しかった。
・スマホでも画面が崩れないようにする調整

## AIの活用
・エラーが発生した際にエラーの原因などを確認し、コードの間違ってる部分などを解説してもらって内容を理解しつつ実装をすすめました。
・ローカル環境での起動方法についておしえてもらいました。

## アプリケーションURL
本番環境へのデプロイ（未実施）
ローカル環境で動作

### ログイン画面
*ログイン画面は先生の画面を使用させていただきました。
![ログイン画面](docs/images/Ami_log-loginpage.png)

### 作品一覧画面
![作品一覧画面](docs/images/Ami_log_listpage.png)

### 作品新規登録画面
![作品登録画面](docs/images/Ami_log_createpage.png)

### 作品詳細画面
![作品詳細画面](docs/images/Ami_log_detailpage.png)

### 作品編集画面
![作品編集画面](docs/images/Ami_log_editpage.png)


## 使用技術
フロントエンド
React
JavaScript
vite
CSS

## バックエンド
Java 21
Spring　boot
Spring　Security
Spring　Data　JPA

## データベース
MySQL

## 開発環境
Docker
Visual Studio Code
intelliJ IDA
Git/GitHub

## ER図
![ER図](docs/images/ER図.png)

## システム構成図 
![システム構成図.png](docs/images/%E3%82%B7%E3%82%B9%E3%83%86%E3%83%A0%E6%A7%8B%E6%88%90%E5%9B%B3.png)

## ローカル環境での起動方法
### リポジトリの取得
git clone https://github.com/ayamizukami219-cmyk/Ami_log
cd Ami_log
###  .env を作る（初回だけ）
.env.exampleをコピーして.envを作る。
.env の ここに自分で決めた… と書かれた 3 か所を、半角英数字の値に書き換えます。
INITIAL_MEMBER_LOGIN_ID と INITIAL_MEMBER_PASSWORD が、ログインに使う ID とパスワード。

### データベースの起動
docker compose up -d
### バックエンドの起動
cd backend
./mvnw spring-boot:run
### フロントエンドの起動
cd frontend
npm install
npm run dev
#### ブラウザでviteの起動時に表示されるURLを開いてください
.env で決めた ID とパスワードでログインします

