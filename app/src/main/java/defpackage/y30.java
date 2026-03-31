package defpackage;

import android.os.Handler;
import java.net.HttpURLConnection;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.ComplaintSignature;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class y30 {
    private final e2 a;
    private final k93 b;
    private final m13 c;
    private final Handler d = new Handler();

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[r30.values().length];
            a = iArr;
            try {
                iArr[r30.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[r30.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[r30.o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public y30(e2 e2Var, k93 k93Var, m13 m13Var) {
        this.a = e2Var;
        this.b = k93Var;
        this.c = m13Var;
    }

    private int i(r30 r30Var) {
        int i = a.a[r30Var.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 500 : 2;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(ChatDialog chatDialog, r30 r30Var, String str, ChatUser chatUser, ChatUser chatUser2, cl0 cl0Var, final e21 e21Var) {
        String d0 = this.a.d0();
        long j = chatDialog.id;
        try {
            HttpURLConnection c = new ht0("https://www.mql5.com/api/chat/complaint").e(this.b.a()).b("token", d0).a("complaintType", i(r30Var)).b("complaintText", str).b("chatId", b01.a(oi.a(j))).b("chatLink", pu.a(chatDialog, chatUser.login)).b("chatAuthorLogin", chatUser2.login).b("chatAuthorName", chatUser2.name).b("chatMessage", cl0Var.i()).b("chatMessageAuthorLogin", chatUser.login).b("chatMessageAuthorName", chatUser.name).a("chatUsersCount", chatDialog.totalUsers).a("chatType", chatDialog.type).b("signature", b01.a(ComplaintSignature.generate(j))).c();
            final int responseCode = c.getResponseCode();
            final boolean equalsIgnoreCase = responseCode == 200 ? "error".equalsIgnoreCase(k11.b(c)) : true;
            if (e21Var != null) {
                this.d.post(new Runnable() { // from class: w30
                    @Override // java.lang.Runnable
                    public final void run() {
                        e21 e21Var2 = e21.this;
                        boolean z = equalsIgnoreCase;
                        e21Var2.a(r1 ? le2.a() : le2.i(Integer.valueOf(responseCode)));
                    }
                });
            }
        } catch (Exception unused) {
            if (e21Var != null) {
                this.d.post(new Runnable() { // from class: x30
                    @Override // java.lang.Runnable
                    public final void run() {
                        e21.this.a(le2.a());
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(ChatUser chatUser, r30 r30Var, String str, final e21 e21Var) {
        try {
            HttpURLConnection c = new ht0("https://www.mql5.com/api/users/complaint").e(this.b.a()).b("token", this.a.d0()).b("signature", b01.a(ComplaintSignature.generate(chatUser.id))).a("complaintType", i(r30Var)).b("complaintText", str).b("userId", b01.a(oi.a(chatUser.id))).c();
            final int responseCode = c.getResponseCode();
            final boolean equalsIgnoreCase = responseCode == 200 ? "error".equalsIgnoreCase(k11.b(c)) : true;
            if (e21Var != null) {
                this.d.post(new Runnable() { // from class: u30
                    @Override // java.lang.Runnable
                    public final void run() {
                        e21 e21Var2 = e21.this;
                        boolean z = equalsIgnoreCase;
                        e21Var2.a(r1 ? le2.a() : le2.i(Integer.valueOf(responseCode)));
                    }
                });
            }
        } catch (Exception unused) {
            if (e21Var != null) {
                this.d.post(new Runnable() { // from class: v30
                    @Override // java.lang.Runnable
                    public final void run() {
                        e21.this.a(le2.a());
                    }
                });
            }
        }
    }

    public void g(final String str, final r30 r30Var, final cl0 cl0Var, final e21 e21Var) {
        e2 e2Var = this.a;
        if (e2Var == null) {
            if (e21Var != null) {
                e21Var.a(le2.a());
                return;
            }
            return;
        }
        final ChatDialog J = e2Var.J(cl0Var.c());
        if (J == null) {
            if (e21Var != null) {
                e21Var.a(le2.a());
                return;
            }
            return;
        }
        final ChatUser E = this.a.E();
        if (E == null) {
            if (e21Var != null) {
                e21Var.a(le2.a());
                return;
            }
            return;
        }
        final ChatUser l1 = this.a.l1(cl0Var.a());
        if (l1 != null) {
            this.c.execute(new Runnable() { // from class: s30
                @Override // java.lang.Runnable
                public final void run() {
                    y30.this.j(J, r30Var, str, l1, E, cl0Var, e21Var);
                }
            });
        } else if (e21Var != null) {
            e21Var.a(le2.a());
        }
    }

    public void h(final String str, final r30 r30Var, final ChatUser chatUser, final e21 e21Var) {
        if (this.a != null && chatUser != null) {
            this.c.execute(new Runnable() { // from class: t30
                @Override // java.lang.Runnable
                public final void run() {
                    y30.this.k(chatUser, r30Var, str, e21Var);
                }
            });
        } else if (e21Var != null) {
            e21Var.a(le2.a());
        }
    }
}
