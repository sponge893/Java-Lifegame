# Java-Lifegame

Java Swing（`java.desktop` モジュール）で実装されたコンウェイのライフゲーム。盤面データ・描画・操作リスナ・自動進行スレッドを `lifegame` パッケージに分割している。

## 構成

- `Main.java`: エントリポイント。15×15 の盤面とコントロールボタン（`Next` / `Undo` / `New Game` / `Auto`）を持つウィンドウを構築
- `BoardModel.java`: 盤面状態（`boolean[][]`）、生死反転、隣接生存数カウント、最大 32 世代分の Undo 履歴、リスナ通知を管理
- `BoardView.java`: グリッドと生存セルの描画、クリック／ドラッグによるセル反転操作を担当
- `BoardListener.java`: モデル更新通知用インターフェース（`updated(BoardModel)`）
- `Auto.java`: 500ms 間隔で `BoardModel#next()` を呼ぶ `Runnable`
- `AutoListener.java`: 自動進行スレッドの開始・停止（`interrupt()`）およびウィンドウ終了時の停止処理
- `NextListener.java`: 1 世代進めるアクションリスナ
- `UndoListener.java`: 直前の盤面状態へ戻すアクションリスナ
- `NewListener.java`: `SwingUtilities.invokeLater(new Main())` による新規ウィンドウ起動
- `module-info.java`: モジュール `lifegame09B25095`（`requires java.desktop;`）

## 操作方法

- **セルの編集**: 盤面クリックで反転、ドラッグで連続反転（クリック時に Undo 履歴へ保存）
- **Next**: 1 世代進める
- **Undo**: 直前の状態に戻す（履歴がある場合のみ有効）
- **Auto**: 500ms 間隔での自動進行の開始／停止
- **New Game**: 新しい `Main` ウィンドウを起動

## ビルド・実行例

Eclipse 等のモジュール対応プロジェクト前提（`module-info.java` に `lifegame09B25095` 定義あり）。コマンドラインからモジュール指定でビルドする場合は以下のように実行する。

```bash
mkdir -p out
javac -d out --module-source-path . \$(find . -name "*.java" ! -path "./.*")
java --module-path out -m lifegame09B25095/lifegame.Main
