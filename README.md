# LoadingView ( like iOS style )

一個輕量的 Android Loading ( iOS style ) 動畫封裝，提供 `BaseActivity` 與 `BaseFragment` 統一管理 Loading View 的顯示與隱藏，並附帶平滑的 fadeIn / fadeOut 動畫效果。

---

## 特色

- 統一的 `showLoading()` / `hideLoading()` 介面
- 平滑的 fadeIn / fadeOut 動畫（150ms）
- 正確處理動畫競爭條件（中途切換不會殘留）
- 安全的生命週期管理，不會造成記憶體洩漏
- 支援 `BaseActivity` 與 `BaseFragment`

---

## Demo

|                    |
| ------------------ |
| ![](docs/demo.png) |

---

## 使用方式

### Activity

繼承 `BaseActivity`，直接呼叫 `showLoading()` / `hideLoading()`：

```kotlin
class MainActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        showLoading()

        // 模擬非同步作業
        lifecycleScope.launch {
            delay(2000)
            hideLoading()
        }
    }
}
```

### Fragment

繼承 `BaseFragment`，傳入 layout id：

```kotlin
class HomeFragment : BaseFragment(R.layout.fragment_home) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        showLoading()

        viewLifecycleOwner.lifecycleScope.launch {
            delay(2000)
            hideLoading()
        }
    }
}
```

### 根據狀態切換

```kotlin
showOrHideLoading(isLoading)
```

---

## API

### BaseActivity / BaseFragment

| 方法 | 說明 |
|------|------|
| `showLoading()` | 顯示 Loading，若已存在則直接 fadeIn |
| `hideLoading()` | 隱藏 Loading，動畫結束後自動移除 View |
| `showOrHideLoading(show: Boolean)` | 根據參數決定顯示或隱藏 |

### View 擴充函式

| 函式 | 說明 |
|------|------|
| `View.fadeIn()` | 將 View 設為 VISIBLE 並淡入（150ms） |
| `View.fadeOut(onEnd: (() -> Unit)?)` | 將 View 淡出後設為 GONE，完成後執行 callback |

---

## 生命週期處理

| 時機 | BaseActivity | BaseFragment |
|------|-------------|-------------|
| 動畫競爭 | `animate().cancel()` 取消前一個動畫 | 同左 |
| 頁面銷毀 | `onDestroy()` 取消動畫並移除 View | `onDestroyView()` 取消動畫並歸零參考 |
| View 不存在 | — | `view as? ViewGroup ?: return` 安全守衛 |

---

## Author

**Alex Yang**  
Android Engineer
🌐 [github.com/m9939418](https://github.com/m9939418)