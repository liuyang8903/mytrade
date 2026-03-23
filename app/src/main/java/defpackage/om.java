package defpackage;

import android.net.Uri;
import java.io.File;
import java.util.List;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.MessageAttachment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public interface om {
    boolean a(ChatDialog chatDialog);

    int b(long j);

    boolean baseInitialize(String str, String str2, String str3, String str4);

    long c(long j);

    int connect(String str);

    int connectionState();

    long currentUserId();

    ChatUser currentUserRecord();

    List d();

    ChatDialog dialog(int i);

    ChatDialog dialogById(long j);

    String dialogSubTitle(long j);

    ChatUser dialogUser(long j, int i, int[] iArr);

    int dialogUsersCount(long j);

    int dialogsCount();

    void disconnect();

    byte[] e(eg1 eg1Var, byte[] bArr, int[] iArr);

    dg1 f(MessageAttachment messageAttachment);

    void filter(String str);

    long filteredCount();

    ChatMessage filteredGet(long j);

    long findPositionInFilterById(long j);

    boolean g(long j);

    void h(long j, byte[] bArr);

    boolean hasToken();

    int i(long j);

    boolean inviteAccessUserToGroup(long j, long j2, long j3);

    int j(String str);

    ChatMessage k(long j);

    void l(long j, int i, File file);

    long m(long j, long j2, Uri uri, int i);

    long messagesCount(long j);

    ChatMessage messagesGet(long j, int i);

    boolean nativeAccessSet(long j, long j2, int i);

    int nativeAuthorize(String str);

    boolean nativeChatUpdate(long j, String str, boolean z, boolean z2, boolean z3, String str2, String str3, String str4, int i);

    boolean nativeDelMessage(long j, long j2);

    int nativeDeleteChat(long j);

    boolean nativeDeleteChatUser(long j, long j2);

    boolean nativeDialogMarkAsReaded(long j, boolean z);

    boolean nativeDialogMute(long j, boolean z);

    void nativeDialogSyncUsers(long j, boolean z);

    byte[] nativeEnrichGet(long j, byte[] bArr);

    boolean nativeFriendsGet(int i, List list);

    List nativeGetDialogs(boolean z);

    List nativeGetMessages(long j, int i);

    ChatDialog[] nativeGetRecommendedChannels(int i);

    boolean nativeInvalidateChat();

    List nativeLoadHistoryMessages(long j, long j2, int i);

    boolean nativeLoadMessages(long j, boolean z);

    List nativeLoadNewMessages(long j, long j2);

    boolean nativeLogout();

    List nativeMessagesSearch(String str, boolean z);

    boolean nativePostMessage(long j, long j2, String str, long[] jArr, long j3);

    void nativeReconnect();

    boolean nativeSearch(String str, List list);

    boolean nativeSearchChannels(String str, List list);

    boolean nativeSearchChatsLocal(String str, List list);

    boolean nativeSendMessages();

    boolean nativeSetClientInfo(long j, long j2, int i, int i2, long j3, int i3, int i4);

    void nativeSetLanguage(String str);

    boolean nativeSetUserBanned(long j, boolean z);

    boolean nativeSync();

    boolean nativeTick();

    long newGroupChat(String str, String str2, boolean z, boolean z2, boolean z3, long[] jArr, long[] jArr2, String str3, String str4, int i);

    long newPrivateChat(long j);

    void pingOnStart();

    long pingToServer(String str);

    boolean resetCompletedComposite();

    void saveCaches();

    void setCurrentDialog(long j);

    long unreadTotal(long j);

    ChatUser userById(long j);

    String userName(long j);
}
