LC_DIR="java/src/main/java/com/soi/leetcode"
if [ ! -d "$LC_DIR" ]; then
  echo "Error: Directory $LC_DIR does not exist."
  exit 1
fi

read -p "Enter the problem link: " URL
# Extract the problem slug from the link
# 1. /problems/와 그 다음 슬래시 사이의 값(문제 slug) 추출
SLUG=$(echo "$URL" | sed -E 's|.*\/problems\/([^\/]+).*|\1|')

# 2. 하이픈(-)을 언더스코어(_)로 모두 치환 (${변수//찾을문자/바꿀문자})
PROBLEM_VAR="${SLUG//-/_}"

# Create the Java file with the problem variable name
FILE_PATH="$LC_DIR/LC_$PROBLEM_VAR.java"

CLASS_NAME="LC_$PROBLEM_VAR"
PACKAGE_NAME="com.soi.leetcode"

cat << EOF > ${FILE_PATH}
package ${PACKAGE_NAME};

/**
* <a href="${URL}">${SLUG}</a>
*/
public class ${CLASS_NAME} {
}
EOF

echo "${CLASS_NAME}.java 파일 생성 완료: ${FILE_PATH}"