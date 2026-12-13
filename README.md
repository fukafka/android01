# Android 课程实验 · 界面布局与组件（实验 1–4）

同一个 Android 工程里完成四次实验的全部界面，用 Run 配置切换启动任意一个界面。

- 包名：`com.norajet.firstgame`
- 12 个 Activity，全部在 `AndroidManifest.xml` 中注册

## 一、开发环境

| 项目 | 版本 / 说明 |
| --- | --- |
| 开发工具 | Android Studio |
| Gradle | 8.13（wrapper，已换腾讯云镜像） |
| Android Gradle Plugin | 8.13.2 |
| Kotlin | 2.0.21 |
| compileSdk / targetSdk | 36 |
| minSdk | 24（Android 7.0） |
| 运行设备 | MuMu 模拟器 / 任意 Android 7.0+ 真机 |

## 二、全部界面一览

### 实验1 · 新建项目

| 题目 | Activity | 说明 |
| --- | --- | --- |
| 第一个 Android 应用 | `MainActivity` | 新建项目时的 Hello 模板 |

### 实验2 · Android 界面布局

| # | 界面 | 布局方式 | Activity | 布局文件 |
| --- | --- | --- | --- | --- |
| 1 | 4×4 文字网格（黑底白框） | LinearLayout（嵌套 + weight 分配） | `LinearLayoutActivity` | `activity_linear.xml` |
| 2 | 菜单列表（快捷键表） | TableLayout（TableRow + stretchColumns） | `TableLayoutActivity` | `activity_table.xml` |
| 3 | 计算器键盘（4×4 按钮） | ConstraintLayout（链 + weight 等分） | `ConstraintActivity1` | `constraint1.xml` |
| 4 | 星际出行界面 | ConstraintLayout（叠放 + 横向链） | `ConstraintActivity2` | `constraint2.xml` |
| 5 | 课程任务清单（可增删、可勾选） | Jetpack Compose | `ComposeActivity` | 无，纯 Kotlin 代码 |

### 实验3 · Android 界面组件

| # | 题目 | 关键 API | Activity | 布局 / 菜单文件 |
| --- | --- | --- | --- | --- |
| 1 | ListView 动物列表（点击 Toast + 发通知） | `SimpleAdapter` + `NotificationCompat` | `AnimalListActivity` | `activity_animal_list.xml`、`item_animal.xml` |
| 2 | 自定义布局 AlertDialog（用户名/密码） | `AlertDialog.Builder.setView()` | `DialogActivity` | `activity_dialog.xml`、`dialog_custom.xml` |
| 3 | XML 定义菜单（字号/颜色/普通项） | `res/menu` + `onCreateOptionsMenu` | `MenuTestActivity` | `activity_menu_test.xml`、`menu/option_menu.xml` |
| 4 | ActionMode 上下文菜单（多选删除） | `startActionMode` + `ActionMode.Callback` | `ActionModeActivity` | `activity_action_mode.xml`、`item_action_mode.xml`、`menu/context_menu.xml` |
| 5 | RecyclerView 动物列表（点击新增一条） | `RecyclerView` + `Adapter` + `ViewHolder` | `RecyclerActivity` | `activity_recycler.xml`、`item_animal_rv.xml` |

### 实验4 · Android Intent

| # | 题目 | 关键 API | Activity | 布局文件 |
| --- | --- | --- | --- | --- |
| 1 | Photo Picker 图片选择与预览 | `ActivityResultContracts.PickVisualMedia` + `ActivityResultLauncher` | `PhotoPickerActivity` | `activity_lab4_photo.xml` |
| 2 | 隐式 Intent 工具箱（网页/拨号/短信/地图/邮件/分享/设置） | `ACTION_VIEW`、`ACTION_DIAL`、`ACTION_SENDTO`、`ACTION_SEND` | `ToolboxActivity` | `activity_lab4_toolbox.xml` |

## 三、怎么运行

**方式一：不改代码，用 Run 配置切界面（推荐）**

1. 工具栏运行按钮左边 → `Edit Configurations...`
2. 选左边 `app` → **Launch** 选 `Specified Activity`
3. 点右边 `...`，选上表中的任意一个 Activity
4. `Apply` → 点绿色三角运行

**方式二：点编辑器里的绿色三角**

打开任意一个 `XxxActivity.kt`，在 `class XxxActivity ...` 那一行行号左边有个绿色小三角，
点它 → `Run 'XxxActivity'`。

> 新增 Activity 必须在 `AndroidManifest.xml` 里登记，否则报
> `The activity 'Xxx' is not declared in AndroidManifest.xml`。
> 用 Specified Activity 启动时还要写 `android:exported="true"`。
>
> 实验3 的第 3、4 题需要 ActionBar，所以这两个 Activity 单独指定了带 ActionBar 的主题；
> 其余界面沿用 `Theme.FirstGame`（NoActionBar）。

## 四、目录结构

```
app/src/main/
├── java/com/norajet/firstgame/
│   ├── MainActivity.kt                 # 实验1
│   ├── LinearLayoutActivity.kt         # 实验2-1
│   ├── TableLayoutActivity.kt          # 实验2-2
│   ├── ConstraintActivity1.kt          # 实验2-3
│   ├── ConstraintActivity2.kt          # 实验2-4
│   ├── ComposeActivity.kt              # 实验2-5
│   ├── AnimalListActivity.kt           # 实验3-1
│   ├── DialogActivity.kt               # 实验3-2
│   ├── MenuTestActivity.kt             # 实验3-3
│   ├── ActionModeActivity.kt           # 实验3-4
│   ├── RecyclerActivity.kt             # 实验3-5
│   ├── PhotoPickerActivity.java        # 实验4-1
│   ├── ToolboxActivity.java            # 实验4-2
│   └── ui/theme/                       # Compose 主题
└── res/
    ├── layout/                         # 各界面布局 + 列表项布局
    ├── menu/                           # option_menu.xml、context_menu.xml
    ├── drawable/                       # 边框、ActionMode 背景、6 张动物图 + 6 张实验2 图标
    └── values/themes.xml               # LayoutCell / TableText / key / Theme.ActionMode
```

实验2-4 用到的 6 个图标来自课程群文件：`space_station_icon`、`rover_icon`、`rocket_icon`、
`galaxy`、`single_arrow`、`double_arrows`；实验3 用到的 6 张动物图来自实验三图片文件夹。

## 五、实验2 实现要点

### 1. LinearLayout 4×4 网格

- 最外层 `LinearLayout` 竖向 + 黑底 `#FF000000` + `padding=24dp`
- 里面 4 个横向 `LinearLayout`，各写 `layout_height=0dp` + `layout_weight=1` → 4 行等高
- 每行 4 个 `TextView`：宽度 `0dp` + `layout_weight` 按份数分宽度（第 2 列给 `1.5`）
- 黑底白字白框由样式 `LayoutCell` 统一配置，边框用 `@drawable/cell_border`
  （XML 没有 border 属性，只能用 `<shape>` + `<stroke>` 画）

### 2. TableLayout 菜单列表

- 根元素 `TableLayout` + `android:stretchColumns="1"` → 第 2 列自动拉伸
- 每个 `<TableRow>` 是一行；直接放在 `TableLayout` 下的控件独占一行
- 列按 `<TableRow>` 里的顺序推断，不用声明列数

### 3. ConstraintLayout 计算器键盘

- 4 行 × 4 列，每行 = 一条横向链
- 沿行方向用"首尾相接"：`Start_toEndOf` / `End_toStartOf`
- 垂直于行方向用"同边对齐"：`Top_toTopOf` / `Bottom_toBottomOf`
- 每行第 1 个按钮负责纵向相接，最后一行改成 `Bottom_toBottomOf="parent"`
- 行列都用 `layout_constraintHorizontal_weight` / `Vertical_weight` = 1 等分
- 每个子 View 至少要有 1 个水平 + 1 个垂直约束，否则不生效

### 4. ConstraintLayout 星际出行界面

- 顶部 3 个页签用横向链 + `weight=1` 三等分
- 每个页签的图标约束到各自文字的 `Start` 和 `End`（左右对齐同一目标 = 居中），文字动图标跟着动
- 中间绿色条：先放一个空 `View` 当底色，再把 DCA / 箭头 / MARS 叠在上面
- "One Way" 用 `paddingEnd` 给右侧双箭头图标腾位置
- 星系用 `layout_constraintVertical_bias` 微调垂直位置

### 5. Jetpack Compose 任务清单

没有布局文件，界面是 Kotlin 函数"画"出来的。

- 状态：`mutableStateListOf` 存任务，`mutableStateOf` 存输入框内容
- `tasks[index] = task.copy(done = checked)`：必须换新对象，Compose 靠引用变化判断重画
- 完成线：`TextDecoration.LineThrough`；计数：`tasks.count { it.done }`
- 每行右侧 `Text("删除")` + `Modifier.clickable { tasks.removeAt(index) }`

## 六、实验3 实现要点

### 1. ListView + SimpleAdapter + 通知

- 数据：`List<Map>`（key 为 `name` / `img`）
- `SimpleAdapter(context, data, item_animal, arrayOf("name","img"), intArrayOf(tvName, ivAnimal))`
  —— `from` 与 `to` 按下标一一配对
- `listView.adapter = adapter` 之后，ListView 按数据条数反复调用 `getView()` 生成行
- 点击：`setOnItemClickListener` → Toast + `NotificationCompat`
- 通知两件必须做的事：Android 8+ 建 `NotificationChannel`；Android 13+ 申请 `POST_NOTIFICATIONS`

### 2. 自定义 AlertDialog

- 单独写 `dialog_custom.xml`，用 `AlertDialog.Builder(this).setView(view).create()`
- 按钮在自己的布局里，**不能用** `setPositiveButton`：先 `create()` 拿到 dialog，
  再给布局里的按钮设点击 + `dialog.dismiss()`
- 密码框用 `android:inputType="textPassword"`

### 3. XML 定义菜单

- `res/menu/option_menu.xml`：`<item>` 里再套 `<menu>` 就是子菜单；
  `<group android:checkableBehavior="single">` 是单选组（自动打勾、互斥）
- `onCreateOptionsMenu` 里 `menuInflater.inflate(...)` 并 **`return true`**
- `onOptionsItemSelected` 里按 `item.itemId` 分支处理
- 字号用 `setTextSize(TypedValue.COMPLEX_UNIT_SP, 10f)`；直接 `textSize = 10f` 单位是 px

### 4. ActionMode 上下文菜单

- 长按：`setOnItemLongClickListener` 里 `startActionMode(callback)`，并 **`return true`**
- `ActionMode.Callback` 四个方法：`onCreateActionMode`（inflate 菜单）、
  `onPrepareActionMode`（刷标题）、`onActionItemClicked`（执行 + `mode.finish()`）、
  `onDestroyActionMode`（`actionMode = null` + 清空选中）
- 行布局自定义（App 图标 + 文字），自定义 Adapter 维护 `selected` 集合
- 选中：整行蓝底 + 白字；**未选中要把背景和文字颜色重置**，否则复用行会串色
- 主题里 `android:actionModeBackground` 必须是 drawable 引用（`action_mode_bg.xml`），不能写颜色值

### 5. RecyclerView

- 依赖：`androidx.recyclerview:recyclerview`（`libs.versions.toml` + `build.gradle.kts`）
- 必须设 `layoutManager`，否则不显示
- 必须自己写 `Adapter` + `ViewHolder`（ViewHolder 缓存 findViewById 结果）
- 点击监听在 `onBindViewHolder` 里**捕获数据对象**而不是 position，插入新行后才不会点错
- 新增一条用 `notifyItemInserted(size - 1)`（局部刷新 + 动画），不能乱传下标

## 七、实验4 实现要点

### 1. Photo Picker 图片选择

- 用 `ActivityResultContracts.PickVisualMedia` 启动系统照片选择器，不需要申请存储权限
- Android 11+ 使用原生照片选择器，低版本自动回退到系统文件选择器
- 结果通过 `ActivityResultLauncher` 回调拿到 `content://` URI，交给 `ImageView.setImageURI` 预览
- 旋转屏幕时把 URI 存入 `onSaveInstanceState`，回来仍能显示

### 2. 隐式 Intent 工具箱

- 网页：`ACTION_VIEW` + `https://`；拨号：`ACTION_DIAL` + `tel:`
- 短信：`ACTION_SENDTO` + `smsto:`，`sms_body` 预填内容
- 地图：`ACTION_VIEW` + `geo:0,0?q=地址`；邮件：`ACTION_SENDTO` + `mailto:`
- 分享：`ACTION_SEND` + `text/plain`，外层用 `createChooser` 打开系统分享面板
- 所有跳转统一走 `open()`，捕获 `ActivityNotFoundException` 并 Toast 提示，避免设备缺少应用时崩溃

## 八、踩坑记录

1. **`The activity 'Xxx' is not declared in AndroidManifest.xml`** —— 新 Activity 没注册
2. **`The activity must be exported or contain an intent-filter`** —— Specified Activity 启动需 `exported="true"`
3. **`Unable to load class 'ijInit1...'`** —— Gradle 脚本缓存损坏，`gradlew --stop` 后删 `~/.gradle/caches/jars-9`
4. **`checkDebugAarMetadata` 失败** —— 依赖版本比 AGP 要求的还新，降级 coreKtx / lifecycle / espresso
5. **Gradle 下载极慢** —— wrapper 换腾讯云镜像，`settings.gradle.kts` 加阿里云镜像
6. **资源合并报错** —— `res/` 下不要放非资源文件（如 `.bak`）
7. **按钮文字自动全大写** —— Material 主题默认 `textAllCaps=true`，加 `android:textAllCaps="false"`
8. **`Unresolved reference: Toast`** —— 少 import，`Alt+Enter` 补
9. **`Unresolved reference: adapter`** —— 变量在初始化表达式里引用自己，改成类成员 `lateinit var`
10. **`expected reference but got (raw string) #FF1B3A6B`** —— `actionModeBackground` 要 drawable 引用
11. **RecyclerView "拖不动"** —— 内容没超过一屏；6 行 × 88dp = 528dp，加点数据就能滚