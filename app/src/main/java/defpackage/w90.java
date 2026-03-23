package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.k;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class w90 {
    private static v90 a = new DataBinderMapperImpl();
    private static DataBindingComponent b = null;

    static k a(DataBindingComponent dataBindingComponent, View view, int i) {
        return a.b(dataBindingComponent, view, i);
    }

    static k b(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        return a.c(dataBindingComponent, viewArr, i);
    }

    private static k c(DataBindingComponent dataBindingComponent, ViewGroup viewGroup, int i, int i2) {
        int childCount = viewGroup.getChildCount();
        int i3 = childCount - i;
        if (i3 == 1) {
            return a(dataBindingComponent, viewGroup.getChildAt(childCount - 1), i2);
        }
        View[] viewArr = new View[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            viewArr[i4] = viewGroup.getChildAt(i4 + i);
        }
        return b(dataBindingComponent, viewArr, i2);
    }

    public static k d(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z) {
        return e(layoutInflater, i, viewGroup, z, b);
    }

    public static k e(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, DataBindingComponent dataBindingComponent) {
        boolean z2 = viewGroup != null && z;
        return z2 ? c(dataBindingComponent, viewGroup, z2 ? viewGroup.getChildCount() : 0, i) : a(dataBindingComponent, layoutInflater.inflate(i, viewGroup, z), i);
    }
}
