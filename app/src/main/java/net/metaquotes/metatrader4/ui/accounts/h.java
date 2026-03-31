package net.metaquotes.metatrader4.ui.accounts;

import android.text.TextUtils;
import defpackage.bd2;
import defpackage.ho1;
import defpackage.ih;
import defpackage.jh;
import defpackage.kh;
import defpackage.lb3;
import defpackage.ze2;
import java.util.HashMap;
import java.util.Objects;
import net.metaquotes.finteza.FintezaConnect;
import net.metaquotes.metatrader4.network.BrokerInfo;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class h extends lb3 {
    private final ih b;
    private final ho1 c = new ho1(c.NONE);
    private final ho1 d = new ho1();
    private final ho1 e = new ho1();
    private final ho1 f = new ho1();
    private final ho1 g = new ho1();
    private final ho1 h = new ho1();
    private final ho1 i = new ho1();
    private final ho1 j = new ho1();
    private final ho1 k = new ho1();
    private final ho1 l = new ho1();
    private final ho1 m = new ho1();
    private BrokerInfo n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements ze2 {
        a() {
        }

        @Override // defpackage.ze2
        public void b(Exception exc) {
            h.this.l.q(Boolean.FALSE);
            h.this.c.q(c.ERROR);
        }

        @Override // defpackage.ze2
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void a(BrokerInfo brokerInfo) {
            if (brokerInfo == null) {
                h.this.d.q(null);
                h.this.e.q(null);
                h.this.f.q(null);
                h.this.g.q(null);
                h.this.h.q(null);
                h.this.i.q(null);
                h.this.j.q(null);
                h.this.k.q(null);
                h.this.m.q(null);
                h.this.c.q(c.NOT_FOUND);
                h.this.l.q(Boolean.FALSE);
                return;
            }
            h.this.n = brokerInfo;
            h.this.d.q(h.this.n.regNumber);
            h.this.e.q(h.this.n.getCompany());
            h.this.f.q(h.this.n.regAddress);
            h.this.g.q(h.this.n.officesLocation);
            h.this.h.q(h.this.n.website);
            h.this.i.q(h.this.n.genericEmail);
            h.this.j.q(h.this.n.abuseEmail);
            h.this.k.q(h.this.n.phone);
            h.this.m.q(new b(h.this.n.regulationStatus, h.this.n.legalCountry));
            h.this.c.q(c.SUCCESS);
            ho1 ho1Var = h.this.l;
            h hVar = h.this;
            ho1Var.q(Boolean.valueOf(hVar.u(hVar.n)));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class b extends bd2 {
        private final String a;
        private final String b;

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        private /* synthetic */ boolean a(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Objects.equals(this.a, bVar.a) && Objects.equals(this.b, bVar.b);
        }

        private /* synthetic */ Object[] b() {
            return new Object[]{this.a, this.b};
        }

        public boolean c() {
            return !TextUtils.isEmpty(this.b) && "Authorized".equals(this.a);
        }

        public boolean d() {
            return !TextUtils.isEmpty(this.b) && "Regulated".equals(this.a);
        }

        public String e() {
            return this.b;
        }

        public final boolean equals(Object obj) {
            return a(obj);
        }

        public String f() {
            return this.a;
        }

        public final int hashCode() {
            return kh.a(this.a, this.b);
        }

        public final String toString() {
            return jh.a(b(), b.class, "a;b");
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum c {
        NONE,
        LOADING,
        SUCCESS,
        NOT_FOUND,
        ERROR
    }

    public h(ih ihVar) {
        this.b = ihVar;
    }

    private boolean H(String str) {
        return "MetaQuotes Software Corp.".equals(str) || "MetaQuotes Ltd.".equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean u(BrokerInfo brokerInfo) {
        return (brokerInfo == null || H(brokerInfo.getCompany())) ? false : true;
    }

    public androidx.lifecycle.q A() {
        return this.k;
    }

    public androidx.lifecycle.q B() {
        return this.f;
    }

    public androidx.lifecycle.q C() {
        return this.d;
    }

    public androidx.lifecycle.q D() {
        return this.m;
    }

    public androidx.lifecycle.q E() {
        return this.c;
    }

    public androidx.lifecycle.q F() {
        return this.h;
    }

    public ho1 G() {
        return this.l;
    }

    public void I(String str) {
        this.c.q(c.LOADING);
        this.b.c(str, new a());
    }

    public androidx.lifecycle.q v() {
        return this.j;
    }

    public String w() {
        if (!u(this.n)) {
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("unit", "label");
        hashMap.put("value", this.n.getCompany());
        FintezaConnect.pushEventOur("Report Broker", hashMap);
        BrokerInfo brokerInfo = this.n;
        String str = brokerInfo.website;
        String str2 = brokerInfo.abuseUrl;
        boolean isEmpty = TextUtils.isEmpty(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        if (isEmpty) {
            return null;
        }
        return str;
    }

    public androidx.lifecycle.q x() {
        return this.e;
    }

    public androidx.lifecycle.q y() {
        return this.i;
    }

    public androidx.lifecycle.q z() {
        return this.g;
    }
}
