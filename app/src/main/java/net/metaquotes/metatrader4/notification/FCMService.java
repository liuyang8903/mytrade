package net.metaquotes.metatrader4.notification;

import android.os.Bundle;
import com.google.firebase.messaging.RemoteMessage;
import defpackage.ae0;
import defpackage.c30;
import defpackage.g52;
import defpackage.l80;
import defpackage.m80;
import defpackage.mk2;
import defpackage.n70;
import defpackage.oh;
import defpackage.pe1;
import defpackage.qu2;
import defpackage.v11;
import defpackage.vj2;
import defpackage.w11;
import defpackage.zg2;
import defpackage.zr0;
import java.util.Map;
import net.metaquotes.channels.b2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class FCMService extends Hilt_FCMService {
    public pe1 w;
    public b2 x;
    private final c30 y;
    private final l80 z;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class a extends mk2 implements zr0 {
        Object q;
        int r;
        final /* synthetic */ RemoteMessage t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(RemoteMessage remoteMessage, n70 n70Var) {
            super(2, n70Var);
            this.t = remoteMessage;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((a) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return FCMService.this.new a(this.t, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.r;
            if (i == 0) {
                g52.b(obj);
                Bundle z = FCMService.this.z(this.t);
                b2 A = FCMService.this.A();
                this.q = zg2.a(z);
                this.r = 1;
                if (A.g(z, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    static final class b extends mk2 implements zr0 {
        int q;
        final /* synthetic */ String s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, n70 n70Var) {
            super(2, n70Var);
            this.s = str;
        }

        @Override // defpackage.zr0
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public final Object r(l80 l80Var, n70 n70Var) {
            return ((b) s(l80Var, n70Var)).x(qu2.a);
        }

        @Override // defpackage.cc
        public final n70 s(Object obj, n70 n70Var) {
            return FCMService.this.new b(this.s, n70Var);
        }

        @Override // defpackage.cc
        public final Object x(Object obj) {
            Object c = w11.c();
            int i = this.q;
            if (i == 0) {
                g52.b(obj);
                b2 A = FCMService.this.A();
                String str = this.s;
                this.q = 1;
                if (A.h(str, this) == c) {
                    return c;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g52.b(obj);
            }
            return qu2.a;
        }
    }

    public FCMService() {
        c30 b2 = vj2.b(null, 1, null);
        this.y = b2;
        this.z = m80.a(ae0.b().N(b2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle z(RemoteMessage remoteMessage) {
        Bundle bundle = new Bundle();
        bundle.putString("from", remoteMessage.d0());
        Map c0 = remoteMessage.c0();
        v11.d(c0, "getData(...)");
        for (Map.Entry entry : c0.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        return bundle;
    }

    public final b2 A() {
        b2 b2Var = this.x;
        if (b2Var != null) {
            return b2Var;
        }
        v11.r("messageHandler");
        return null;
    }

    public final pe1 B() {
        pe1 pe1Var = this.w;
        if (pe1Var != null) {
            return pe1Var;
        }
        v11.r("messageService");
        return null;
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void q(RemoteMessage remoteMessage) {
        v11.e(remoteMessage, "remoteMessage");
        if (B().a()) {
            return;
        }
        oh.b(this.z, null, null, new a(remoteMessage, null), 3, null);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void s(String str) {
        v11.e(str, "token");
        if (B().a()) {
            return;
        }
        oh.b(this.z, null, null, new b(str, null), 3, null);
    }
}
