package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import defpackage.z03;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class xy2 {

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class a {
        private static String[] b = {"ar", "fa"};
        private String a;

        public a(String str) {
            this.a = str;
        }

        private boolean c(String str) {
            for (String str2 : b) {
                if (str.equals(str2)) {
                    return true;
                }
            }
            return false;
        }

        public String a(String str) {
            if (c(this.a)) {
                return "[" + str + "/]";
            }
            return "[/" + str + "]";
        }

        public String b(String str) {
            return "[" + str + "]";
        }
    }

    public static SpannableString a(String str, int i, String str2, String str3) {
        a aVar = new a(str3);
        String b = aVar.b(str);
        String a2 = aVar.a(str);
        int indexOf = str2.indexOf(b);
        int indexOf2 = str2.indexOf(a2) - b.length();
        try {
            SpannableString spannableString = new SpannableString(str2.replace(b, "").replace(a2, ""));
            spannableString.setSpan(new ForegroundColorSpan(i), indexOf, indexOf2, 33);
            return spannableString;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    public static void b(Activity activity, View view) {
        if (activity == null || view == null) {
            return;
        }
        ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static void c(Window window, View view) {
        if (d(view)) {
            f03.a(window, view).a(z03.m.a());
        }
    }

    public static boolean d(View view) {
        z03 J;
        return (view == null || (J = ix2.J(view)) == null || !J.q(z03.m.a())) ? false : true;
    }

    public static void e(Context context, Uri uri) {
        if (context == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(uri);
            context.startActivity(intent);
        } catch (ActivityNotFoundException | SecurityException unused) {
        }
    }

    public static void f(Context context, String str) {
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            str = "http://" + str;
        }
        e(context, Uri.parse(str));
    }

    public static void g(TextView textView, int i, String str, View.OnClickListener onClickListener, String str2) {
        textView.setText(a("link", i, str, str2));
        textView.setOnClickListener(onClickListener);
    }

    public static void h(Context context, EditText editText) {
        if (context == null) {
            return;
        }
        editText.requestFocus();
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(editText, 2);
        }
    }

    public static void i(Window window, View view) {
        if (d(view)) {
            return;
        }
        f03.a(window, view).e(z03.m.a());
    }
}
