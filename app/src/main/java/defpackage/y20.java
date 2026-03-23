package defpackage;

import android.os.Handler;
import java.net.HttpURLConnection;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.ChatUser;
import net.metaquotes.channels.ComplaintSignature;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class y20 {
    private final d2 a;
    private final uv2 b;
    private final dp2 c;
    private final Handler d = new Handler();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[r20.values().length];
            a = iArr;
            try {
                iArr[r20.m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[r20.n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[r20.o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public y20(d2 d2Var, uv2 uv2Var, dp2 dp2Var) {
        this.a = d2Var;
        this.b = uv2Var;
        this.c = dp2Var;
    }

    private int i(r20 r20Var) {
        int i = a.a[r20Var.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 500 : 2;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(ChatDialog chatDialog, r20 r20Var, String str, ChatUser chatUser, ChatUser chatUser2, pi0 pi0Var, final sx0 sx0Var) {
        String d0 = this.a.d0();
        long j = chatDialog.id;
        try {
            HttpURLConnection c = new jp0("https://www.mql5.com/api/chat/complaint").e(this.b.a()).b("token", d0).a("complaintType", i(r20Var)).b("complaintText", str).b("chatId", ov0.a(yh.a(j))).b("chatLink", xt.a(chatDialog, chatUser.login)).b("chatAuthorLogin", chatUser2.login).b("chatAuthorName", chatUser2.name).b("chatMessage", pi0Var.i()).b("chatMessageAuthorLogin", chatUser.login).b("chatMessageAuthorName", chatUser.name).a("chatUsersCount", chatDialog.totalUsers).a("chatType", chatDialog.type).b("signature", ov0.a(ComplaintSignature.generate(j))).c();
            final int responseCode = c.getResponseCode();
            final boolean equalsIgnoreCase = responseCode == 200 ? "error".equalsIgnoreCase(xw0.b(c)) : true;
            if (sx0Var != null) {
                this.d.post(new Runnable() { // from class: w20
                    @Override // java.lang.Runnable
                    public final void run() {
                        sx0 sx0Var2 = sx0.this;
                        boolean z = equalsIgnoreCase;
                        sx0Var2.a(r1 ? r42.a() : r42.i(Integer.valueOf(responseCode)));
                    }
                });
            }
        } catch (Exception unused) {
            if (sx0Var != null) {
                this.d.post(new Runnable() { // from class: x20
                    @Override // java.lang.Runnable
                    public final void run() {
                        sx0.this.a(r42.a());
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(ChatUser chatUser, r20 r20Var, String str, final sx0 sx0Var) {
        try {
            HttpURLConnection c = new jp0("https://www.mql5.com/api/users/complaint").e(this.b.a()).b("token", this.a.d0()).b("signature", ov0.a(ComplaintSignature.generate(chatUser.id))).a("complaintType", i(r20Var)).b("complaintText", str).b("userId", ov0.a(yh.a(chatUser.id))).c();
            final int responseCode = c.getResponseCode();
            final boolean equalsIgnoreCase = responseCode == 200 ? "error".equalsIgnoreCase(xw0.b(c)) : true;
            if (sx0Var != null) {
                this.d.post(new Runnable() { // from class: u20
                    @Override // java.lang.Runnable
                    public final void run() {
                        sx0 sx0Var2 = sx0.this;
                        boolean z = equalsIgnoreCase;
                        sx0Var2.a(r1 ? r42.a() : r42.i(Integer.valueOf(responseCode)));
                    }
                });
            }
        } catch (Exception unused) {
            if (sx0Var != null) {
                this.d.post(new Runnable() { // from class: v20
                    @Override // java.lang.Runnable
                    public final void run() {
                        sx0.this.a(r42.a());
                    }
                });
            }
        }
    }

    public void g(final String str, final r20 r20Var, final pi0 pi0Var, final sx0 sx0Var) {
        d2 d2Var = this.a;
        if (d2Var == null) {
            if (sx0Var != null) {
                sx0Var.a(r42.a());
                return;
            }
            return;
        }
        final ChatDialog J = d2Var.J(pi0Var.c());
        if (J == null) {
            if (sx0Var != null) {
                sx0Var.a(r42.a());
                return;
            }
            return;
        }
        final ChatUser E = this.a.E();
        if (E == null) {
            if (sx0Var != null) {
                sx0Var.a(r42.a());
                return;
            }
            return;
        }
        final ChatUser l1 = this.a.l1(pi0Var.a());
        if (l1 != null) {
            this.c.execute(new Runnable() { // from class: s20
                @Override // java.lang.Runnable
                public final void run() {
                    y20.this.j(J, r20Var, str, l1, E, pi0Var, sx0Var);
                }
            });
        } else if (sx0Var != null) {
            sx0Var.a(r42.a());
        }
    }

    public void h(final String str, final r20 r20Var, final ChatUser chatUser, final sx0 sx0Var) {
        if (this.a != null && chatUser != null) {
            this.c.execute(new Runnable() { // from class: t20
                @Override // java.lang.Runnable
                public final void run() {
                    y20.this.k(chatUser, r20Var, str, sx0Var);
                }
            });
        } else if (sx0Var != null) {
            sx0Var.a(r42.a());
        }
    }
}
