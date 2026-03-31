package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.xy1;
import java.util.Collection;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public interface DateSelector<S> extends Parcelable {
    String R(Context context);

    int S(Context context);

    boolean V();

    Collection b0();

    Object d0();

    void h0(long j);

    String t(Context context);

    Collection w();

    View x(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, xy1 xy1Var);
}
