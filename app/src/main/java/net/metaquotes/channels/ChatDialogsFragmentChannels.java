package net.metaquotes.channels;

import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.c12;
import defpackage.dx0;
import defpackage.ff;
import defpackage.jl1;
import defpackage.oq1;
import defpackage.p12;
import defpackage.pq1;
import defpackage.qk1;
import defpackage.sx0;
import defpackage.uq;
import defpackage.x12;
import defpackage.xe;
import defpackage.xy2;
import defpackage.yp1;
import net.metaquotes.channels.ChatDialogsFragmentChannels;
import net.metaquotes.channels.i0;
import net.metaquotes.channels.z;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ChatDialogsFragmentChannels extends n1 {
    uq k1;
    private ff l1;
    private final sx0 m1;
    private final pq1 n1;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements pq1 {
        a() {
        }

        @Override // defpackage.pq1
        public /* synthetic */ void a(Object obj) {
            oq1.b(this, obj);
        }

        @Override // defpackage.pq1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(Pair pair) {
            ChatDialogsFragmentChannels.this.z3((w) pair.first, (Long) pair.second);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
        this.m1 = new sx0() { // from class: os
            @Override // defpackage.sx0
            public final void a(Object obj) {
                ChatDialogsFragmentChannels.this.Z3((Boolean) obj);
            }
        };
        this.n1 = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z3(Boolean bool) {
        this.a1.N(bool.booleanValue());
        if (bool.booleanValue()) {
            xy2.i(Q1().getWindow(), this.a1.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a4(String str) {
        this.a1.P(str);
    }

    private void b4() {
        if (this.y0.a()) {
            return;
        }
        this.l1.P(this.Z0.y(R1()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c4(i0 i0Var) {
        switch (b.a[i0Var.a.ordinal()]) {
            case 1:
                U3(((Long) i0Var.b).longValue(), z.b.USER);
                break;
            case 2:
                S3(((Long) i0Var.b).longValue(), z.b.ICON);
                break;
            case 3:
                S3(((Long) i0Var.b).longValue(), z.b.UNREAD_MARK);
                break;
            case 4:
                b4();
                break;
            case 5:
                R3(i0Var.b);
                break;
            case 6:
                E3();
                break;
            case 7:
                this.Z0.O(true);
                break;
            case 8:
                e4();
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d4() {
        Bundle bundle = new Bundle();
        bundle.putString("TITLE", o0(x12.t));
        if (this.y0.a()) {
            this.O0.d(c12.w0, c12.H2, bundle);
        } else {
            this.O0.d(c12.v0, c12.H2, null);
        }
    }

    private void e4() {
        jl1 a2 = new jl1.a().g(c12.R, true).a();
        NavHostFragment.o2(this).N(qk1.a.b(Uri.parse("app://net.metaquotes.channels/onboarding")).a(), a2);
    }

    @Override // net.metaquotes.channels.c0
    protected int i3() {
        return p12.r;
    }

    @Override // net.metaquotes.channels.c0, net.metaquotes.channels.n, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        xe xeVar = new xe(Q1(), R1(), view, this.M0, this.N0, this.k1, this.X0);
        this.a1 = xeVar;
        xeVar.L(this.n1);
        this.l1 = new ff(Q1(), R1(), view).P(this.Z0.y(R1())).Q(new dx0() { // from class: net.metaquotes.channels.f0
            @Override // defpackage.dx0
            public final void a() {
                ChatDialogsFragmentChannels.this.O3();
            }
        }).T(this.m1).U(new sx0() { // from class: ls
            @Override // defpackage.sx0
            public final void a(Object obj) {
                ChatDialogsFragmentChannels.this.a4((String) obj);
            }
        }).S(new dx0() { // from class: ms
            @Override // defpackage.dx0
            public final void a() {
                ChatDialogsFragmentChannels.this.d4();
            }
        });
        if (this.y0.a()) {
            this.l1.y();
        }
        this.Z0.C().j(t0(), new yp1() { // from class: ns
            @Override // defpackage.yp1
            public final void d(Object obj) {
                ChatDialogsFragmentChannels.this.c4((i0) obj);
            }
        });
    }

    @Override // net.metaquotes.channels.c0
    protected void n3() {
        super.n3();
        if (this.L0 == -1) {
            this.L0 = 3;
        }
    }
}
