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
import defpackage.fm1;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@fm1.b("activity")
/* loaded from: classes.dex */
public class e3 extends fm1 {
    public static final a f = new a(null);
    private final Context d;
    private final Activity e;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a {
        public /* synthetic */ a(sa0 sa0Var) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class b extends sk1 {
        private Intent t;
        private String u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(fm1 fm1Var) {
            super(fm1Var);
            v11.e(fm1Var, "activityNavigator");
        }

        private final String M(Context context, String str) {
            if (str == null) {
                return null;
            }
            String packageName = context.getPackageName();
            v11.d(packageName, "getPackageName(...)");
            return yi2.x(str, "${applicationId}", packageName, false, 4, null);
        }

        @Override // defpackage.sk1
        public void B(Context context, AttributeSet attributeSet) {
            v11.e(context, "context");
            v11.e(attributeSet, "attrs");
            super.B(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, t22.a);
            v11.d(obtainAttributes, "obtainAttributes(...)");
            T(M(context, obtainAttributes.getString(t22.f)));
            String string = obtainAttributes.getString(t22.b);
            if (string != null) {
                if (string.charAt(0) == '.') {
                    string = context.getPackageName() + string;
                }
                P(new ComponentName(context, string));
            }
            O(obtainAttributes.getString(t22.c));
            String M = M(context, obtainAttributes.getString(t22.d));
            if (M != null) {
                Q(Uri.parse(M));
            }
            R(M(context, obtainAttributes.getString(t22.e)));
            obtainAttributes.recycle();
        }

        @Override // defpackage.sk1
        public boolean H() {
            return false;
        }

        public final String I() {
            Intent intent = this.t;
            if (intent != null) {
                return intent.getAction();
            }
            return null;
        }

        public final ComponentName J() {
            Intent intent = this.t;
            if (intent != null) {
                return intent.getComponent();
            }
            return null;
        }

        public final String K() {
            return this.u;
        }

        public final Intent L() {
            return this.t;
        }

        public final b O(String str) {
            if (this.t == null) {
                this.t = new Intent();
            }
            Intent intent = this.t;
            v11.b(intent);
            intent.setAction(str);
            return this;
        }

        public final b P(ComponentName componentName) {
            if (this.t == null) {
                this.t = new Intent();
            }
            Intent intent = this.t;
            v11.b(intent);
            intent.setComponent(componentName);
            return this;
        }

        public final b Q(Uri uri) {
            if (this.t == null) {
                this.t = new Intent();
            }
            Intent intent = this.t;
            v11.b(intent);
            intent.setData(uri);
            return this;
        }

        public final b R(String str) {
            this.u = str;
            return this;
        }

        public final b T(String str) {
            if (this.t == null) {
                this.t = new Intent();
            }
            Intent intent = this.t;
            v11.b(intent);
            intent.setPackage(str);
            return this;
        }

        @Override // defpackage.sk1
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof b) && super.equals(obj)) {
                Intent intent = this.t;
                if ((intent != null ? intent.filterEquals(((b) obj).t) : ((b) obj).t == null) && v11.a(this.u, ((b) obj).u)) {
                    return true;
                }
            }
            return false;
        }

        @Override // defpackage.sk1
        public int hashCode() {
            int hashCode = super.hashCode() * 31;
            Intent intent = this.t;
            int filterHashCode = (hashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
            String str = this.u;
            return filterHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // defpackage.sk1
        public String toString() {
            ComponentName J = J();
            StringBuilder sb = new StringBuilder();
            sb.append(super.toString());
            if (J != null) {
                sb.append(" class=");
                sb.append(J.getClassName());
            } else {
                String I = I();
                if (I != null) {
                    sb.append(" action=");
                    sb.append(I);
                }
            }
            String sb2 = sb.toString();
            v11.d(sb2, "toString(...)");
            return sb2;
        }
    }

    public e3(Context context) {
        Object obj;
        v11.e(context, "context");
        this.d = context;
        Iterator it = wb2.d(context, new lr0() { // from class: d3
            @Override // defpackage.lr0
            public final Object g(Object obj2) {
                Context r;
                r = e3.r((Context) obj2);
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
        v11.e(context, "it");
        if (context instanceof ContextWrapper) {
            return ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    @Override // defpackage.fm1
    public boolean o() {
        Activity activity = this.e;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }

    @Override // defpackage.fm1
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public b c() {
        return new b(this);
    }

    @Override // defpackage.fm1
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public sk1 f(b bVar, Bundle bundle, jl1 jl1Var, fm1.a aVar) {
        Intent intent;
        int intExtra;
        String encode;
        v11.e(bVar, "destination");
        if (bVar.L() == null) {
            throw new IllegalStateException(("Destination " + bVar.s() + " does not have an Intent set.").toString());
        }
        Intent intent2 = new Intent(bVar.L());
        if (bundle != null) {
            intent2.putExtras(bundle);
            String K = bVar.K();
            if (K != null && K.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(K);
                while (matcher.find()) {
                    Bundle a2 = l82.a(bundle);
                    String group = matcher.group(1);
                    v11.b(group);
                    if (!l82.b(a2, group)) {
                        throw new IllegalArgumentException(("Could not find " + group + " in " + bundle + " to fill data pattern " + K).toString());
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    ri1 ri1Var = (ri1) bVar.o().get(group);
                    ml1 a3 = ri1Var != null ? ri1Var.a() : null;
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
        if (jl1Var != null && jl1Var.j()) {
            intent2.addFlags(536870912);
        }
        Activity activity = this.e;
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", bVar.s());
        Resources resources = this.d.getResources();
        if (jl1Var != null) {
            int c = jl1Var.c();
            int d = jl1Var.d();
            if ((c <= 0 || !v11.a(resources.getResourceTypeName(c), "animator")) && (d <= 0 || !v11.a(resources.getResourceTypeName(d), "animator"))) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", c);
                v11.b(intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", d));
            } else {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring popEnter resource " + resources.getResourceName(c) + " and popExit resource " + resources.getResourceName(d) + " when launching " + bVar);
            }
        }
        this.d.startActivity(intent2);
        if (jl1Var != null && this.e != null) {
            int a4 = jl1Var.a();
            int b2 = jl1Var.b();
            if ((a4 > 0 && v11.a(resources.getResourceTypeName(a4), "animator")) || (b2 > 0 && v11.a(resources.getResourceTypeName(b2), "animator"))) {
                Log.w("ActivityNavigator", "Activity destinations do not support Animator resource. Ignoring enter resource " + resources.getResourceName(a4) + " and exit resource " + resources.getResourceName(b2) + "when launching " + bVar);
            } else if (a4 >= 0 || b2 >= 0) {
                this.e.overridePendingTransition(z22.a(a4, 0), z22.a(b2, 0));
            }
        }
        return null;
    }
}
