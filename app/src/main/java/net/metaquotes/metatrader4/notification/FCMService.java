package net.metaquotes.metatrader4.notification;

import android.os.Bundle;
import com.google.firebase.messaging.RemoteMessage;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.c40;
import defpackage.ci;
import defpackage.dg0;
import defpackage.hs2;
import defpackage.k61;
import defpackage.l61;
import defpackage.mk1;
import defpackage.nw2;
import defpackage.s80;
import defpackage.uv2;
import defpackage.w90;
import defpackage.x90;
import java.util.Map;
import net.metaquotes.channels.c2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class FCMService extends Hilt_FCMService {
    public mk1 w;
    public c2 x;
    private final c40 y;
    private final w90 z;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        Object n;
        int o;
        final /* synthetic */ RemoteMessage q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(RemoteMessage remoteMessage, s80 s80Var) {
            super(2, s80Var);
            this.q = remoteMessage;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return FCMService.this.new a(this.q, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.o;
            if (i == 0) {
                bf2.b(obj);
                Bundle z = FCMService.this.z(this.q);
                c2 A = FCMService.this.A();
                this.n = hs2.a(z);
                this.o = 1;
                if (A.g(z, this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;
        final /* synthetic */ String p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, s80 s80Var) {
            super(2, s80Var);
            this.p = str;
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return FCMService.this.new b(this.p, s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                c2 A = FCMService.this.A();
                String str = this.p;
                this.n = 1;
                if (A.h(str, this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    public FCMService() {
        c40 b2 = uv2.b(null, 1, null);
        this.y = b2;
        this.z = x90.a(dg0.b().U(b2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle z(RemoteMessage remoteMessage) {
        Bundle bundle = new Bundle();
        bundle.putString("from", remoteMessage.n0());
        Map m0 = remoteMessage.m0();
        k61.d(m0, "getData(...)");
        for (Map.Entry entry : m0.entrySet()) {
            bundle.putString((String) entry.getKey(), (String) entry.getValue());
        }
        return bundle;
    }

    public final c2 A() {
        c2 c2Var = this.x;
        if (c2Var != null) {
            return c2Var;
        }
        k61.r("messageHandler");
        return null;
    }

    public final mk1 B() {
        mk1 mk1Var = this.w;
        if (mk1Var != null) {
            return mk1Var;
        }
        k61.r("messageService");
        return null;
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void q(RemoteMessage remoteMessage) {
        k61.e(remoteMessage, "remoteMessage");
        if (B().a()) {
            return;
        }
        ci.b(this.z, null, null, new a(remoteMessage, null), 3, null);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void s(String str) {
        k61.e(str, "token");
        if (B().a()) {
            return;
        }
        ci.b(this.z, null, null, new b(str, null), 3, null);
    }
}
