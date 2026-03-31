package defpackage;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import defpackage.rs1;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@rs1.b("activity")
/* loaded from: classes.dex */
public class x2 extends rs1 {
    public static final a f = new a(null);
    private final Context d;
    private final Activity e;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a {
        public /* synthetic */ a(qc0 qc0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class b extends ar1 {
        private Intent t;
        private String u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(rs1 rs1Var) {
            super(rs1Var);
            k61.e(rs1Var, "activityNavigator");
        }

        private final String O(Context context, String str) {
            if (str == null) {
                return null;
            }
            String packageName = context.getPackageName();
            k61.d(packageName, "getPackageName(...)");
            return vu2.D(str, "${applicationId}", packageName, false, 4, null);
        }

        @Override // defpackage.ar1
        public void C(Context context, AttributeSet attributeSet) {
            k61.e(context, "context");
            k61.e(attributeSet, "attrs");
            super.C(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, dc2.a);
            k61.d(obtainAttributes, "obtainAttributes(...)");
            T(O(context, obtainAttributes.getString(dc2.f)));
            String string = obtainAttributes.getString(dc2.b);
            if (string != null) {
                if (string.charAt(0) == '.') {
                    string = context.getPackageName() + string;
                }
                Q(new ComponentName(context, string));
            }
            P(obtainAttributes.getString(dc2.c));
            String O = O(context, obtainAttributes.getString(dc2.d));
            if (O != null) {
                R(Uri.parse(O));
            }
            S(O(context, obtainAttributes.getString(dc2.e)));
            obtainAttributes.recycle();
        }

        @Override // defpackage.ar1
        public boolean J() {
            return false;
        }

        public final String K() {
            Intent intent = this.t;
            if (intent != null) {
                return intent.getAction();
            }
            return null;
        }

        public final ComponentName L() {
            Intent intent = this.t;
            if (intent != null) {
                return intent.getComponent();
            }
            return null;
        }

        public final String M() {
            return this.u;
        }

        public final Intent N() {
            return this.t;
        }

        public final b P(String str) {
            if (this.t == null) {
                this.t = new Intent();
            }
            Intent intent = this.t;
            k61.b(intent);
            intent.setAction(str);
            return this;
        }

        public final b Q(ComponentName componentName) {
            if (this.t == null) {
                this.t = new Intent();
            }
            Intent intent = this.t;
            k61.b(intent);
            intent.setComponent(componentName);
            return this;
        }

        public final b R(Uri uri) {
            if (this.t == null) {
                this.t = new Intent();
            }
            Intent intent = this.t;
            k61.b(intent);
            intent.setData(uri);
            return this;
        }

        public final b S(String str) {
            this.u = str;
            return this;
        }

        public final b T(String str) {
            if (this.t == null) {
                this.t = new Intent();
            }
            Intent intent = this.t;
            k61.b(intent);
            intent.setPackage(str);
            return this;
        }

        @Override // defpackage.ar1
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b) && super.equals(obj)) {
                Intent intent = this.t;
                if ((intent != null ? intent.filterEquals(((b) obj).t) : ((b) obj).t == null) && k61.a(this.u, ((b) obj).u)) {
                    return true;
                }
            }
            return false;
        }

        @Override // defpackage.ar1
        public int hashCode() {
            int hashCode = super.hashCode() * 31;
            Intent intent = this.t;
            int filterHashCode = (hashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
            String str = this.u;
            return filterHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // defpackage.ar1
        public String toString() {
            ComponentName L = L();
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            if (L != null) {
                sb.append(" class=");
                sb.append(L.getClassName());
            } else {
                String K = K();
                if (K != null) {
                    sb.append(" action=");
                    sb.append(K);
                }
            }
            String sb2 = sb.toString();
            k61.d(sb2, "toString(...)");
            return sb2;
        }
    }

    public x2(Context context) {
        Object obj;
        k61.e(context, "context");
        this.d = context;
        Iterator it = xm2.f(context, new nv0() { // from class: w2
            @Override // defpackage.nv0
            public final Object invoke(Object obj2) {
                Context r;
                r = x2.r((Context) obj2);
                return r;
            }
        }).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (((Context) obj) instanceof Activity) {
                    break;
                }
            }
        }
        this.e = (Activity) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Context r(Context context) {
        k61.e(context, "it");
        if (context instanceof ContextWrapper) {
            return ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    @Override // defpackage.rs1
    public boolean o() {
        Activity activity = this.e;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }

    @Override // defpackage.rs1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public b c() {
        return new b(this);
    }

    @Override // defpackage.rs1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public ar1 f(b bVar, Bundle bundle, rr1 rr1Var, rs1.a aVar) {
        Intent intent;
        int intExtra;
        String encode;
        k61.e(bVar, "destination");
        if (bVar.N() == null) {
            throw new IllegalStateException(("Destination " + bVar.r() + " does not have an Intent set.").toString());
        }
        Intent intent2 = new Intent(bVar.N());
        if (bundle != null) {
            intent2.putExtras(bundle);
            String M = bVar.M();
            if (M != null && M.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(M);
                while (matcher.find()) {
                    Bundle a2 = bj2.a(bundle);
                    String group = matcher.group(1);
                    k61.b(group);
                    if (!bj2.b(a2, group)) {
                        throw new IllegalArgumentException(("Could not find " + group + " in " + bundle + " to fill data pattern " + M).toString());
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    zo1 zo1Var = (zo1) bVar.n().get(group);
                    ur1 a3 = zo1Var != null ? zo1Var.a() : null;
                    if (a3 == null || (encode = a3.i(a3.a(bundle, group))) == null) {
                        encode = Uri.encode(String.valueOf(bundle.get(group)));
                    }
                    stringBuffer.append(encode);
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        if (this.e == null) {
            intent2.addFlags(268435456);
        }
        if (rr1Var != null && rr1Var.j()) {
            intent2.addFlags(536870912);
        }
        Activity activity = this.e;
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", bVar.r());
        Resources resources = this.d.getResources();
        if (rr1Var != null) {
            int c = rr1Var.c();
            int d = rr1Var.d();
            if ((c <= 0 || !k61.a(resources.getResourceTypeName(c), "animator")) && (d <= 0 || !k61.a(resources.getResourceTypeName(d), "animator"))) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", c);
                k61.b(intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", d));
            } else {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring popEnter resource " + resources.getResourceName(c) + " and popExit resource " + resources.getResourceName(d) + " when launching " + bVar);
            }
        }
        this.d.startActivity(intent2);
        if (rr1Var != null && this.e != null) {
            int a4 = rr1Var.a();
            int b2 = rr1Var.b();
            if ((a4 > 0 && k61.a(resources.getResourceTypeName(a4), "animator")) || (b2 > 0 && k61.a(resources.getResourceTypeName(b2), "animator"))) {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring enter resource " + resources.getResourceName(a4) + " and exit resource " + resources.getResourceName(b2) + "when launching " + bVar);
            } else if (a4 >= 0 || b2 >= 0) {
                this.e.overridePendingTransition(jc2.a(a4, 0), jc2.a(b2, 0));
            }
        }
        return null;
    }
}
