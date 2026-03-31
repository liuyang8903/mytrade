package net.metaquotes.channels;

import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.e21;
import defpackage.ff;
import defpackage.hb2;
import defpackage.ma2;
import defpackage.mr;
import defpackage.of;
import defpackage.p11;
import defpackage.py1;
import defpackage.qy1;
import defpackage.rr1;
import defpackage.sc3;
import defpackage.yq1;
import defpackage.za2;
import defpackage.zx1;
import net.metaquotes.channels.ChatDialogsFragmentChannels;
import net.metaquotes.channels.i0;
import net.metaquotes.channels.z;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ChatDialogsFragmentChannels extends o1 {
    mr k1;
    private of l1;
    private final e21 m1;
    private final qy1 n1;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements qy1 {
        a() {
        }

        @Override // defpackage.qy1
        public /* synthetic */ void a(Object obj) {
            py1.b(this, obj);
        }

        @Override // defpackage.qy1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Pair pair) {
            ChatDialogsFragmentChannels.this.B3((w) pair.first, (Long) pair.second);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[i0.a.values().length];
            a = iArr;
            try {
                iArr[i0.a.UPDATE_DIALOG_USER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[i0.a.UPDATE_DIALOG_AVATAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[i0.a.UPDATE_UNREAD_DIALOG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[i0.a.UPDATE_TOOLBAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[i0.a.UNSUBSCRIBE_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[i0.a.UNSUBSCRIBE_SUCCESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[i0.a.SUBSCRIBE_SUCCESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[i0.a.STATE_UNREGISTERED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public ChatDialogsFragmentChannels() {
        super(1);
        this.m1 = new e21() { // from class: gt
            @Override // defpackage.e21
            public final void a(Object obj) {
                ChatDialogsFragmentChannels.this.b4((Boolean) obj);
            }
        };
        this.n1 = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b4(Boolean bool) {
        this.a1.N(bool.booleanValue());
        if (bool.booleanValue()) {
            sc3.i(Q1().getWindow(), this.a1.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c4(String str) {
        this.a1.P(str);
    }

    private void d4() {
        if (this.y0.a()) {
            return;
        }
        this.l1.P(this.Z0.r(R1()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e4(i0 i0Var) {
        switch (b.a[i0Var.a.ordinal()]) {
            case 1:
                W3(((Long) i0Var.b).longValue(), z.b.USER);
                break;
            case 2:
                U3(((Long) i0Var.b).longValue(), z.b.ICON);
                break;
            case 3:
                U3(((Long) i0Var.b).longValue(), z.b.UNREAD_MARK);
                break;
            case 4:
                d4();
                break;
            case 5:
                T3(i0Var.b);
                break;
            case 6:
                G3();
                break;
            case 7:
                this.Z0.H(true);
                break;
            case 8:
                g4();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f4() {
        Bundle bundle = new Bundle();
        bundle.putString("TITLE", o0(hb2.t));
        if (this.y0.a()) {
            this.O0.d(ma2.t0, ma2.C2, bundle);
        } else {
            this.O0.d(ma2.s0, ma2.C2, null);
        }
    }

    private void g4() {
        rr1 a2 = new rr1.a().g(ma2.O, true).a();
        NavHostFragment.o2(this).N(yq1.a.b(Uri.parse("app://net.metaquotes.channels/onboarding")).a(), a2);
    }

    @Override // net.metaquotes.channels.c0
    protected int k3() {
        return za2.r;
    }

    @Override // net.metaquotes.channels.c0, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        e1.j(this.b1).c().a();
        ff ffVar = new ff(Q1(), R1(), view, this.M0, this.N0, this.k1, this.X0);
        this.a1 = ffVar;
        ffVar.L(this.n1);
        this.l1 = new of(Q1(), R1(), view).P(this.Z0.r(R1())).Q(new p11() { // from class: net.metaquotes.channels.f0
            @Override // defpackage.p11
            public final void a() {
                ChatDialogsFragmentChannels.this.Q3();
            }
        }).T(this.m1).U(new e21() { // from class: dt
            @Override // defpackage.e21
            public final void a(Object obj) {
                ChatDialogsFragmentChannels.this.c4((String) obj);
            }
        }).S(new p11() { // from class: et
            @Override // defpackage.p11
            public final void a() {
                ChatDialogsFragmentChannels.this.f4();
            }
        });
        if (this.y0.a()) {
            this.l1.y();
        }
        this.Z0.v().j(t0(), new zx1() { // from class: ft
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ChatDialogsFragmentChannels.this.e4((i0) obj);
            }
        });
    }

    @Override // net.metaquotes.channels.c0
    protected void p3() {
        super.p3();
        if (this.L0 == -1) {
            this.L0 = 3;
        }
    }

    @Override // net.metaquotes.channels.n
    protected boolean r2() {
        return false;
    }
}
