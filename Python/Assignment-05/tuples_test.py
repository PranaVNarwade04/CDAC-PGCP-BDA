# Source - https://stackoverflow.com/a/1810218
# Posted by Bartosz Kołodziej
# Retrieved 2026-09-10, License - CC BY-SA 2.5

tuples=("People","new","old")

def parse(s):
    tuples = s.split('), ')
    out = []
    for x in tuples:
        a,b = x.strip('()').split(', ')
        out.append((float(a),float(b)))
    print(out)
    return out

parse(s)