# JNI Native Methods Reference

本文档列出了 MetaTrader 4 Android 项目中所有 JNI native 方法声明，共计 355 个方法，分布在 29 个 Java 文件中。

## Native 库

项目使用两个 native 库：
- **libmt4.so** — 核心交易终端功能（通过 `System.loadLibrary("mt4")` 加载）
- **libchannels.so** — MQL5 聊天和社交功能（通过 `System.loadLibrary("channels")` 加载）

## 概览

| # | 类名 | 文件路径 | 所属库 | native方法数 |
|---|---|---|---|---|
| 1 | SocketChatEngine | net/metaquotes/channels/SocketChatEngine.java | libchannels.so | 83 |
| 2 | TerminalHistory | net/metaquotes/metatrader4/terminal/TerminalHistory.java | libmt4.so | 57 |
| 3 | TerminalTrade | net/metaquotes/metatrader4/terminal/TerminalTrade.java | libmt4.so | 35 |
| 4 | NotificationsBase | net/metaquotes/channels/NotificationsBase.java | libchannels.so | 22 |
| 5 | TerminalAccounts | net/metaquotes/metatrader4/terminal/TerminalAccounts.java | libmt4.so | 22 |
| 6 | TerminalNews | net/metaquotes/metatrader4/terminal/TerminalNews.java | libmt4.so | 17 |
| 7 | TerminalSelected | net/metaquotes/metatrader4/terminal/TerminalSelected.java | libmt4.so | 17 |
| 8 | TerminalServers | net/metaquotes/metatrader4/terminal/TerminalServers.java | libmt4.so | 15 |
| 9 | TerminalMail | net/metaquotes/metatrader4/terminal/TerminalMail.java | libmt4.so | 14 |
| 10 | TerminalNetwork | net/metaquotes/metatrader4/terminal/TerminalNetwork.java | libmt4.so | 12 |
| 11 | TerminalObject | net/metaquotes/metatrader4/terminal/TerminalObject.java | libmt4.so | 9 |
| 12 | TerminalNative | net/metaquotes/metatrader4/terminal/TerminalNative.java | libmt4.so | 7 |
| 13 | TerminalSymbols | net/metaquotes/metatrader4/terminal/TerminalSymbols.java | libmt4.so | 7 |
| 14 | ChartRenderer | net/metaquotes/metatrader4/terminal/ChartRenderer.java | libmt4.so | 6 |
| 15 | ChannelsBinFileAnalyticsBase | net/metaquotes/analytics/data/ChannelsBinFileAnalyticsBase.java | libchannels.so | 5 |
| 16 | Journal | net/metaquotes/metatrader4/tools/Journal.java | libmt4.so | 5 |
| 17 | MQString | net/metaquotes/metatrader4/tools/MQString.java | libmt4.so | 5 |
| 18 | ExceptionHandler | net/metaquotes/metatrader4/tools/ExceptionHandler.java | libmt4.so | 3 |
| 19 | MT4Application | net/metaquotes/metatrader4/MT4Application.java | libmt4.so | 2 |
| 20 | DownloadDispatcher | net/metaquotes/channels/DownloadDispatcher.java | libchannels.so | 2 |
| 21 | NativeAvatar | net/metaquotes/channels/NativeAvatar.java | libchannels.so | 2 |
| 22 | ChatApi | net/metaquotes/channels/ChatApi.java | libchannels.so | 1 |
| 23 | ComplaintSignature | net/metaquotes/channels/ComplaintSignature.java | libchannels.so | 1 |
| 24 | ConnectionState | net/metaquotes/channels/ConnectionState.java | libchannels.so | 1 |
| 25 | CryptUtil | net/metaquotes/channels/CryptUtil.java | libchannels.so | 1 |
| 26 | MiniatureBase | net/metaquotes/channels/MiniatureBase.java | libchannels.so | 1 |
| 27 | WhiteLabelsLoader | net/metaquotes/metatrader4/network/WhiteLabelsLoader.java | libmt4.so | 1 |
| 28 | BrokerSignature | net/metaquotes/tools/BrokerSignature.java | libmt4.so | 1 |
| 29 | ContactDevSignature | net/metaquotes/tools/ContactDevSignature.java | libmt4.so | 1 |

---

## 1. SocketChatEngine

- **文件**: `app/src/main/java/net/metaquotes/channels/SocketChatEngine.java`
- **Native库**: `libchannels.so`
- **方法数**: 83

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native boolean inviteUserToGroup(long, long)` | 421 |
| private | `native ChatMessage messagesGetById(long)` | 423 |
| private | `native long nativeBeginFile()` | 425 |
| private static | `native boolean nativeBlurImage(int[], int, int)` | 427 |
| private | `native boolean nativeChatClose(long, boolean)` | 429 |
| private | `native void nativeCloseDownloads()` | 431 |
| private | `native void nativeCloseUploads()` | 433 |
| private | `native void nativeEndFile(long)` | 435 |
| private | `native long nativeFileUpload(UploadJob, String, int)` | 437 |
| private static | `native long nativeFirstUnreadMessageId(long)` | 439 |
| private static | `native int nativeFirstUnreadMessagePosition(long)` | 441 |
| private static | `native boolean nativeIsDialogReaded(long)` | 443 |
| private static | `native int nativeLastReaded(long)` | 445 |
| private | `native long nativePostFile(long, long, String, int, boolean)` | 447 |
| private | `native boolean nativePreviewChannel(long, String, String, String, int)` | 449 |
| public static | `native String nativeToken()` | 451 |
| public | `native boolean baseInitialize(String, String, String, String)` | 562 |
| public | `native int connect(String)` | 570 |
| public | `native int connectionState()` | 573 |
| public | `native long currentUserId()` | 576 |
| public | `native ChatUser currentUserRecord()` | 579 |
| public | `native ChatDialog dialog(int)` | 589 |
| public | `native ChatDialog dialogById(long)` | 592 |
| public | `native String dialogSubTitle(long)` | 595 |
| public | `native ChatUser dialogUser(long, int, int[])` | 598 |
| public | `native int dialogUsersCount(long)` | 601 |
| public | `native int dialogsCount()` | 604 |
| public | `native void disconnect()` | 607 |
| public final | `native void filter(String)` | 652 |
| public final | `native long filteredCount()` | 655 |
| public final | `native ChatMessage filteredGet(long)` | 658 |
| public | `native long findPositionInFilterById(long)` | 661 |
| public | `native boolean hasToken()` | 697 |
| public | `native boolean inviteAccessUserToGroup(long, long, long)` | 705 |
| public | `native boolean isCompletedComposite()` | 707 |
| public | `native boolean isCompositeInProcess()` | 709 |
| public final | `native long messagesCount()` | 764 |
| public final | `native long messagesCount(long)` | 767 |
| public final | `native ChatMessage messagesGet(long, int)` | 770 |
| public | `native boolean nativeAccessSet(long, long, int)` | 773 |
| public | `native int nativeAuthorize(String)` | 776 |
| public | `native boolean nativeChatUpdate(long, String, boolean, boolean, boolean, String, String, String, int)` | 779 |
| public | `native boolean nativeDelMessage(long, long)` | 782 |
| public | `native int nativeDeleteChat(long)` | 785 |
| public | `native boolean nativeDeleteChatUser(long, long)` | 788 |
| public | `native boolean nativeDialogMarkAsReaded(long, boolean)` | 791 |
| public | `native boolean nativeDialogMute(long, boolean)` | 794 |
| public | `native void nativeDialogSyncUsers(long, boolean)` | 797 |
| public | `native byte[] nativeEnrichGet(long, byte[])` | 800 |
| public | `native boolean nativeFriendsGet(int, List<ChatUser>)` | 803 |
| public | `native boolean nativeGetBannedUsers(List<ChatUser>)` | 805 |
| public | `native List<Object> nativeGetDialogs(boolean)` | 808 |
| public | `native List<bx0> nativeGetMessages(long, int)` | 811 |
| public | `native ChatDialog[] nativeGetRecommendedChannels(int)` | 814 |
| public | `native boolean nativeInvalidateChat()` | 817 |
| public | `native List<bx0> nativeLoadHistoryMessages(long, long, int)` | 820 |
| public | `native boolean nativeLoadMessages(long, boolean)` | 823 |
| public | `native List<bx0> nativeLoadNewMessages(long, long)` | 826 |
| public | `native boolean nativeLogout()` | 829 |
| public | `native List<ChatMessage> nativeMessagesSearch(String, boolean)` | 832 |
| public | `native byte[] nativeMiniature(int, byte[], int[])` | 834 |
| public | `native DialogItem[] nativeMkViewIndex(boolean)` | 836 |
| public | `native boolean nativePostMessage(long, long, String, long[], long)` | 839 |
| public | `native void nativeReconnect()` | 842 |
| public | `native boolean nativeSearch(String, List<ChatUser>)` | 845 |
| public | `native boolean nativeSearchChannels(String, List<ChatDialog>)` | 848 |
| public | `native boolean nativeSearchChatsLocal(String, List<ChatDialog>)` | 851 |
| public | `native boolean nativeSendMessages()` | 854 |
| public | `native boolean nativeSetClientInfo(long, long, int, int, long, int, int)` | 857 |
| public | `native void nativeSetLanguage(String)` | 860 |
| public | `native boolean nativeSetUserBanned(long, boolean)` | 863 |
| public | `native boolean nativeSync()` | 866 |
| public | `native boolean nativeTick()` | 869 |
| public | `native long newGroupChat(String, String, boolean, boolean, boolean, long[], long[], String, String, int)` | 872 |
| public | `native long newPrivateChat(long)` | 875 |
| public | `native void pingOnStart()` | 878 |
| public | `native long pingToServer(String)` | 881 |
| public | `native boolean resetCompletedComposite()` | 884 |
| public | `native void saveCaches()` | 887 |
| public | `native void setCurrentDialog(long)` | 890 |
| public final | `native long unreadTotal(long)` | 893 |
| public | `native ChatUser userById(long)` | 896 |
| public | `native String userName(long)` | 899 |

---

## 2. TerminalHistory

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/terminal/TerminalHistory.java`
- **Native库**: `libmt4.so`
- **方法数**: 57

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native boolean initialize(int, String)` | 96 |
| private | `native boolean initializeIndicators(String)` | 98 |
| private | `native boolean initializeObjects()` | 100 |
| private | `native boolean loadChart(String, boolean)` | 102 |
| private | `native void shutdown(boolean)` | 104 |
| public final | `native boolean historyChartAskLine()` | 164 |
| public final | `native boolean historyChartAskLine(boolean)` | 166 |
| public final | `native int historyChartBorderRight()` | 168 |
| public final | `native boolean historyChartClick(float, float)` | 170 |
| public final | `native void historyChartColorScheme(int, boolean)` | 172 |
| public final | `native void historyChartColorScheme(ChartColorInfo, boolean)` | 174 |
| public final | `native int historyChartCursorMode()` | 176 |
| public final | `native void historyChartCursorMode(int)` | 178 |
| public final | `native boolean historyChartDataWindow()` | 180 |
| public final | `native boolean historyChartDataWindow(boolean)` | 182 |
| public final | `native ChartColorInfo historyChartGetCurrentColors()` | 184 |
| public final | `native ChartColorInfo historyChartGetDefaultColors(int, boolean)` | 186 |
| public final | `native int historyChartMode()` | 188 |
| public final | `native boolean historyChartMode(int)` | 190 |
| public final | `native boolean historyChartMove(float, float, float, float, float, float)` | 192 |
| public final | `native boolean historyChartOHLC()` | 194 |
| public final | `native boolean historyChartOHLC(boolean)` | 196 |
| public final | `native boolean historyChartObjShared()` | 198 |
| public final | `native boolean historyChartObjShared(boolean)` | 200 |
| public final | `native boolean historyChartPeriod(int)` | 202 |
| public final | `native boolean historyChartPointerDown(float, float)` | 204 |
| public final | `native boolean historyChartPointerUp(float, float)` | 206 |
| public final | `native boolean historyChartRuler(int, float, float)` | 208 |
| protected final | `native boolean historyChartSave()` | 210 |
| public final | `native int historyChartScale()` | 212 |
| public final | `native void historyChartScale(float, float)` | 214 |
| public final | `native void historyChartScaleSet(float)` | 216 |
| public final | `native boolean historyChartSeparator()` | 218 |
| public final | `native boolean historyChartSeparator(boolean)` | 220 |
| public final | `native void historyChartStopMove()` | 222 |
| public final | `native boolean historyChartSymbol(int)` | 224 |
| public final | `native boolean historyChartSymbol(MQString)` | 226 |
| public final | `native int historyChartTextColor()` | 228 |
| public final | `native boolean historyChartTrade()` | 230 |
| public final | `native boolean historyChartTrade(boolean)` | 232 |
| public final | `native boolean historyChartVolumes()` | 234 |
| public final | `native boolean historyChartVolumes(boolean)` | 236 |
| public final | `native boolean historyChartWindows(List<ChartWindowInfo>)` | 238 |
| public final | `native int historyIndicatorAdd(boolean)` | 240 |
| public final | `native int historyIndicatorCreate(int, String)` | 242 |
| public final | `native void historyIndicatorDelete()` | 244 |
| public final | `native boolean historyIndicatorDelete(int, int)` | 246 |
| public final | `native boolean historyIndicatorInfo(int, int, IndicatorInfo)` | 248 |
| public final | `native boolean historyIndicatorInfo(IndicatorInfo)` | 250 |
| public final | `native boolean historyIndicatorLevelsDefault()` | 252 |
| public final | `native boolean historyIndicatorLevelsDefault(int, int)` | 254 |
| public final | `native boolean historyIndicatorSettingsDefault()` | 256 |
| public final | `native boolean historyIndicatorSettingsDefault(int, int)` | 258 |
| public final | `native boolean historyIndicatorUpdate(int, int, IndicatorInfo)` | 260 |
| public final | `native boolean historyIndicatorUpdate(IndicatorInfo)` | 262 |
| public final | `native boolean historyIndicatorsGet(List<IndicatorDescription>)` | 264 |
| public final | `native void historySync()` | 266 |

---

## 3. TerminalTrade

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/terminal/TerminalTrade.java`
- **Native库**: `libmt4.so`
- **方法数**: 35

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native void closeBase()` | 22 |
| private | `native boolean loadBase(String)` | 24 |
| private | `native void saveBase()` | 26 |
| public final | `native boolean isRiskAccepted()` | 54 |
| public final | `native void riskAccept(boolean)` | 56 |
| public final | `native boolean setCustomTradePeriod(long, long, boolean)` | 64 |
| public final | `native boolean setTradePeriod(int, boolean)` | 66 |
| public final | `native boolean tradeAllowed()` | 77 |
| public final | `native boolean tradeCheckTimeout()` | 79 |
| public final | `native boolean tradeCheckTransaction(TradeTransaction)` | 81 |
| public final | `native boolean tradeContextBusy()` | 83 |
| public final | `native int tradeContextState()` | 85 |
| public final | `native TradeTransaction tradeContextTransaction()` | 87 |
| public final | `native TradeRecord tradeGet(int)` | 89 |
| public final | `native boolean tradeGet(List<TradeRecord>)` | 91 |
| public final | `native boolean tradeGetInfo(TradeInfoRecord)` | 93 |
| public final | `native boolean tradeGetProfit(SelectedInfo, String)` | 95 |
| public final | `native boolean tradeHistoryFilter(MQString)` | 97 |
| public final | `native TradeRecord tradeHistoryGet(int)` | 99 |
| public final | `native boolean tradeHistoryInfo(HistoryInfoRecord)` | 101 |
| public final | `native String tradeHistoryOrdersSymbolAt(int)` | 103 |
| public final | `native int tradeHistoryOrdersSymbolsCount()` | 105 |
| public final | `native boolean tradeHistorySort(int, boolean)` | 107 |
| public final | `native boolean tradeHistorySortDirection()` | 109 |
| public final | `native int tradeHistorySortMode()` | 111 |
| public final | `native int tradeHistoryTotal()` | 113 |
| public final | `native boolean tradeIsCloseByEnabled(int)` | 115 |
| public final | `native boolean tradeIsMultiCloseByEnabled(int)` | 117 |
| public final | `native boolean tradePeriod(long[])` | 119 |
| public final | `native boolean tradePositionExist()` | 121 |
| public final | `native boolean tradeSort(int, boolean)` | 123 |
| public final | `native boolean tradeSortDirection()` | 125 |
| public final | `native int tradeSortMode()` | 127 |
| public final | `native boolean tradeTransaction(TradeTransaction)` | 129 |
| public final | `native boolean tradeUpdate(TradeRecord)` | 131 |

---

## 4. NotificationsBase

- **文件**: `app/src/main/java/net/metaquotes/channels/NotificationsBase.java`
- **Native库**: `libchannels.so`
- **方法数**: 22

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native boolean baseInitialize(String)` | 29 |
| private | `native void baseShutdown()` | 31 |
| public final | `native boolean add(long, long, String, String, String)` | 33 |
| public | `native boolean addEnrichment(long, String, String, String, String, String, byte[], int, int)` | 35 |
| public final | `native boolean delete(long)` | 37 |
| public final | `native void deleteAll()` | 39 |
| public final | `native void deleteAllInGroup(String)` | 41 |
| public final | `native void filter(String)` | 43 |
| public final | `native int filteredCount()` | 45 |
| public | `native PushDialogItem[] getAllGroups()` | 47 |
| public final | `native PushMessage getById(long)` | 49 |
| public final | `native PushMessage getByPosition(int, String)` | 51 |
| public final | `native int getCountInGroup(String)` | 53 |
| public final | `native PushMessage getFiltered(int)` | 55 |
| public | `native PushDialogItem getGroup(String)` | 57 |
| public final | `native PushMessage getLastMessage(String)` | 59 |
| public final | `native int getUnreadCount(String)` | 61 |
| public final | `native void markCategoryAsRead(String)` | 63 |
| public | `native void markMessageAsRead(long)` | 65 |
| public | `native boolean searchGroups(String, List<PushDialogItem>)` | 67 |
| public | `native boolean searchMessages(String, List<PushDialogItem>)` | 69 |
| public final | `native int total()` | 71 |

---

## 5. TerminalAccounts

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/terminal/TerminalAccounts.java`
- **Native库**: `libmt4.so`
- **方法数**: 22

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native boolean accountsBaseInitialize(String)` | 26 |
| private | `native void accountsBaseShutdown()` | 28 |
| private | `native boolean accountsDelete(long)` | 30 |
| private | `native void accountsMQID(long)` | 32 |
| private | `native boolean accountsSetCampaign(String)` | 34 |
| private | `native void accountsUNIQSet(long)` | 36 |
| public final | `native boolean accountsAdd(byte[], MQString, long, String)` | 79 |
| public final | `native boolean accountsAllocate(byte[], MQString, MQString, MQString, MQString, String, String, String, int, int)` | 81 |
| public final | `native void accountsAllocationCancel()` | 83 |
| public final | `native boolean accountsChangePassword(int, String, String)` | 85 |
| public final | `native AccountRecord accountsGet(long)` | 88 |
| public final | `native boolean accountsGet(List<AccountRecord>)` | 90 |
| public final | `native boolean accountsIsBasesVisible()` | 92 |
| public | `native boolean accountsOTPBind(boolean, long, String, byte[])` | 94 |
| public | `native void accountsOTPBindCancel()` | 96 |
| public | `native boolean accountsOTPCheck(char[])` | 98 |
| public | `native int accountsOTPGet()` | 100 |
| (package) | `native boolean accountsOTPInitialize(String)` | 102 |
| public | `native boolean accountsOTPIsSet()` | 104 |
| public | `native boolean accountsOTPPassword(char[], char[])` | 106 |
| public | `native void accountsOTPSet(String)` | 108 |
| public final | `native int accountsTotal()` | 110 |

---

## 6. TerminalNews

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/terminal/TerminalNews.java`
- **Native库**: `libmt4.so`
- **方法数**: 17

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native boolean newsBaseInitialize(String)` | 16 |
| public | `native boolean newsAddToFavorites(long)` | 30 |
| protected | `native void newsBaseShutdown()` | 32 |
| public | `native boolean newsBodyGet(long)` | 34 |
| public | `native Object newsBodyGetText(long)` | 36 |
| public | `native boolean newsDelete(long)` | 38 |
| public | `native void newsDeleteAll()` | 40 |
| public | `native int newsFavoritesCount()` | 42 |
| public final | `native boolean newsGetByCategoriesOrFavorites(int, List<NewsMessage>)` | 44 |
| public final | `native boolean newsGetCategories(int, List<NewsCategory>)` | 46 |
| public | `native boolean newsNeedFavorites()` | 48 |
| public | `native boolean newsRemoveFromFavorites(long)` | 50 |
| public | `native boolean newsSave()` | 52 |
| public | `native boolean newsSetCategories(List<NewsCategory>)` | 54 |
| public | `native void newsShowFavorites(boolean)` | 56 |
| public final | `native int newsTotal()` | 58 |
| public | `native void setReaded(long)` | 71 |

---

## 7. TerminalSelected

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/terminal/TerminalSelected.java`
- **Native库**: `libmt4.so`
- **方法数**: 17

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native void closeBase()` | 17 |
| private | `native boolean loadBase(String)` | 19 |
| public final | `native boolean selectedAdd(int)` | 48 |
| public final | `native boolean selectedAdd(MQString)` | 50 |
| public final | `native boolean selectedCanDelete(int)` | 52 |
| public final | `native boolean selectedDelete(int[])` | 54 |
| public final | `native SelectedRecord selectedGet(MQString)` | 56 |
| public final | `native boolean selectedGet(List<SelectedRecord>)` | 58 |
| public final | `native SelectedRecord selectedGetAt(int)` | 60 |
| public final | `native TradeSymbol selectedGetTradable(int)` | 62 |
| public final | `native boolean selectedGetTradable(List<TradeSymbol>)` | 64 |
| public final | `native boolean selectedHasTradable()` | 66 |
| public final | `native boolean selectedIsTradable(int)` | 68 |
| public final | `native boolean selectedIsTradable(MQString)` | 70 |
| public final | `native void selectedSave()` | 72 |
| public final | `native boolean selectedShift(int, int)` | 74 |
| public final | `native boolean selectedUpdate(int, SelectedRecord)` | 76 |

---

## 8. TerminalServers

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/terminal/TerminalServers.java`
- **Native库**: `libmt4.so`
- **方法数**: 15

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native boolean addServer(Context, String, String, String, String, int, int, boolean, String[], int[], String[])` | 27 |
| public static | `native ServerRecord get(byte[])` | 29 |
| private | `native int serversBaseInitialize(String, List<String>)` | 31 |
| private | `native void serversBaseShutdown()` | 33 |
| private | `native boolean updateServer(String, String, String, String, int, int, boolean, String[], int[], String[])` | 35 |
| public final | `native ServerRecord filteredAt(int)` | 91 |
| public final | `native int filteredCount()` | 93 |
| public | `native byte[] getServerHash(String)` | 95 |
| public final | `native boolean serversFilter(String, String, List<ServerRecord>, boolean)` | 97 |
| public final | `native ServerRecord serversFind(String)` | 99 |
| public final | `native ServerRecord serversGet(String)` | 101 |
| public final | `native boolean serversGet(List<ServerRecord>)` | 103 |
| public final | `native ServerLabelInfo serversGetLabelInfo(byte[])` | 105 |
| public final | `native void serversPreferential(List<String>)` | 107 |
| public final | `native ServerRecord seversGetForAccount(long)` | 109 |

---

## 9. TerminalMail

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/terminal/TerminalMail.java`
- **Native库**: `libmt4.so`
- **方法数**: 14

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native boolean mailBaseInitialize(String, long, String, AssetManager)` | 19 |
| private | `native void mailBaseShutdown()` | 21 |
| public | `native MailAddress mailAddressGet(int)` | 43 |
| public | `native int mailAddressTotal()` | 45 |
| public | `native boolean mailDelete(long)` | 47 |
| public | `native void mailDeleteAll()` | 49 |
| public | `native MailMessage mailGetById(long)` | 51 |
| public | `native boolean mailIsMailEnabled()` | 53 |
| public | `native boolean mailSend(long, MQString, String, MQString, int)` | 55 |
| public | `native boolean mailSetReaded(long)` | 57 |
| public | `native int mailTotal()` | 59 |
| public | `native int mailUnreadCount()` | 61 |
| public | `native MailMessage mailViewGet(int)` | 63 |
| public | `native Object mailViewGetText(long)` | 65 |

---

## 10. TerminalNetwork

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/terminal/TerminalNetwork.java`
- **Native库**: `libmt4.so`
- **方法数**: 12

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private static | `native String internalNetworkSrvLast()` | 21 |
| private static | `native String internalNetworkSrvid()` | 23 |
| private | `native boolean networkAccountStorePassword()` | 25 |
| private | `native boolean networkGetAccountName(MQString)` | 27 |
| private | `native boolean networkInnerConnect(long, MQString, boolean, boolean)` | 119 |
| private | `native boolean networkInnerConnect(long, boolean, boolean)` | 121 |
| private | `native void networkInnerDisconnect()` | 123 |
| private | `native boolean networkPointName(MQString)` | 125 |
| private | `native boolean networkServerName(MQString)` | 127 |
| public final | `native int networkConnectionState()` | 214 |
| public | `native String networkLinkId()` | 216 |
| public final | `native void networkSetAvailable(boolean)` | 218 |

---

## 11. TerminalObject

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/terminal/TerminalObject.java`
- **Native库**: `libmt4.so`
- **方法数**: 9

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native boolean internalObjectDelete(String)` | 15 |
| private | `native boolean objectUpdate(String, ObjectInfo, byte[])` | 17 |
| public | `native ObjectInfo objectDefaultGet(String)` | 31 |
| public | `native ObjectInfo objectInfoGet(String)` | 33 |
| public | `native boolean objectSelect(int)` | 35 |
| public | `native int objectSelected()` | 37 |
| public | `native String objectTapTest(float, float)` | 39 |
| public | `native boolean objectValidateName(String)` | 41 |
| public | `native boolean objectsInfoGet(List<ObjectInfoLight>)` | 43 |

---

## 12. TerminalNative

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/terminal/TerminalNative.java`
- **Native库**: `libmt4.so`
- **方法数**: 7

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| public static | `native String getAndroidID()` | 14 |
| public static | `native String getDeviceID()` | 16 |
| public final | `native int getBuildVersion()` | 18 |
| public | `native long getSyncTime()` | 20 |
| protected final | `native boolean initialize(Context)` | 22 |
| public | `native void setUnixTimeDelta(long)` | 24 |
| protected final | `native void shutdown()` | 26 |

---

## 13. TerminalSymbols

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/terminal/TerminalSymbols.java`
- **Native库**: `libmt4.so`
- **方法数**: 7

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native boolean loadBase(String)` | 19 |
| private | `native void shutdownBases()` | 21 |
| public final | `native boolean symbolsGet(int, List<SymbolRecord>, boolean)` | 42 |
| public final | `native boolean symbolsGet(MQString, List<SymbolRecord>, boolean)` | 44 |
| public final | `native boolean symbolsGetGroups(List<SymbolsGroupRecord>)` | 46 |
| public final | `native SymbolInfo symbolsInfo(int)` | 48 |
| public final | `native SymbolInfo symbolsInfo(MQString)` | 50 |

---

## 14. ChartRenderer

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/terminal/ChartRenderer.java`
- **Native库**: `libmt4.so`
- **方法数**: 6

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native boolean drawFrame()` | 149 |
| private | `native void onSurfaceCreated(int)` | 229 |
| private | `native void resize(int, int)` | 231 |
| public | `native void setAlphabet(String, Object, byte[], int, int, int, int, float)` | 234 |
| private | `native void setBanner(Object, int, int)` | 236 |
| public | `native void shutdownGl()` | 301 |

---

## 15. ChannelsBinFileAnalyticsBase

- **文件**: `app/src/main/java/net/metaquotes/analytics/data/ChannelsBinFileAnalyticsBase.java`
- **Native库**: `libchannels.so`
- **方法数**: 5

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| public | `native boolean addTrackInfo(String, long)` | 18 |
| public | `native boolean baseInitialize(String)` | 26 |
| public final | `native ChannelsAnalyticsTrackInfo getInfoByKey(String)` | 28 |
| public | `native int total()` | 30 |
| public | `native boolean updateTrackInfo(String, long)` | 32 |

---

## 16. Journal

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/tools/Journal.java`
- **Native库**: `libmt4.so`
- **方法数**: 5

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| public static | `native long getPtr()` | 59 |
| private static | `native void internalAdd(String, String)` | 71 |
| private static | `native void internalDebug(String)` | 73 |
| private static | `native void internalFlush()` | 75 |
| private static | `native void internalShutdown()` | 77 |

---

## 17. MQString

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/tools/MQString.java`
- **Native库**: `libmt4.so`
- **方法数**: 5

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native boolean add(byte[])` | 23 |
| private | `native byte charAt(int, long, int)` | 77 |
| private | `native boolean getChars(byte[], long, int)` | 83 |
| private | `native int length(long, int)` | 85 |
| private | `native void recycle(long)` | 87 |

---

## 18. ExceptionHandler

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/tools/ExceptionHandler.java`
- **Native库**: `libmt4.so`
- **方法数**: 3

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private static | `native boolean dump(String, String, String[], String[])` | 50 |
| private static | `native boolean initialize(Context, String)` | 111 |
| public static | `native void setScreenInfo(String)` | 113 |

---

## 19. MT4Application

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/MT4Application.java`
- **Native库**: `libmt4.so`
- **方法数**: 2

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native boolean initialize()` | 79 |
| private | `native boolean registration(Context)` | 98 |

---

## 20. DownloadDispatcher

- **文件**: `app/src/main/java/net/metaquotes/channels/DownloadDispatcher.java`
- **Native库**: `libchannels.so`
- **方法数**: 2

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native boolean nativeFileDownload(long, String, int, DownloadJob)` | 283 |
| private | `native int nativeFileState(long)` | 285 |

---

## 21. NativeAvatar

- **文件**: `app/src/main/java/net/metaquotes/channels/NativeAvatar.java`
- **Native库**: `libchannels.so`
- **方法数**: 2

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| public static | `native int getAvatar(long, byte[], boolean, byte[])` | 6 |
| public static | `native boolean setAvatar(long, byte[])` | 8 |

---

## 22. ChatApi

- **文件**: `app/src/main/java/net/metaquotes/channels/ChatApi.java`
- **Native库**: `libchannels.so`
- **方法数**: 1

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| public static | `native void initialize(Context, long, int)` | 12 |

---

## 23. ComplaintSignature

- **文件**: `app/src/main/java/net/metaquotes/channels/ComplaintSignature.java`
- **Native库**: `libchannels.so`
- **方法数**: 1

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| public static | `native byte[] generate(long)` | 6 |

---

## 24. ConnectionState

- **文件**: `app/src/main/java/net/metaquotes/channels/ConnectionState.java`
- **Native库**: `libchannels.so`
- **方法数**: 1

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| public static | `native int getState()` | 6 |

---

## 25. CryptUtil

- **文件**: `app/src/main/java/net/metaquotes/channels/CryptUtil.java`
- **Native库**: `libchannels.so`
- **方法数**: 1

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| public | `native byte[] encryptAES(byte[], int, int)` | 23 |

---

## 26. MiniatureBase

- **文件**: `app/src/main/java/net/metaquotes/channels/MiniatureBase.java`
- **Native库**: `libchannels.so`
- **方法数**: 1

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native boolean add(int, byte[], byte[], int, int)` | 8 |

---

## 27. WhiteLabelsLoader

- **文件**: `app/src/main/java/net/metaquotes/metatrader4/network/WhiteLabelsLoader.java`
- **Native库**: `libmt4.so`
- **方法数**: 1

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| public final | `native boolean processLabels(ByteBuffer, int, String, boolean, Map<String, String>)` | 414 |

---

## 28. BrokerSignature

- **文件**: `app/src/main/java/net/metaquotes/tools/BrokerSignature.java`
- **Native库**: `libmt4.so`
- **方法数**: 1

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| private | `native byte[] generate(byte[])` | 17 |

---

## 29. ContactDevSignature

- **文件**: `app/src/main/java/net/metaquotes/tools/ContactDevSignature.java`
- **Native库**: `libmt4.so`
- **方法数**: 1

| 访问修饰符 | 方法签名 | 行号 |
|---|---|---|
| public | `native byte[] getSignature(long)` | 6 |
