#include <jni.h>
#include "GameJNI.h"

static int gridSize;
static int board[5][5];
static int currentPlayer = 1; // 1 for PLAYER1, 2 for PLAYER2
static bool gameEnded = false;
static int winner = 0; // 0 for NONE, 1 for P1, 2 for P2

bool isBoardFull() {
    for (int i = 0; i < gridSize; ++i) {
        for (int j = 0; j < gridSize; ++j) {
            if (board[i][j] == 0) {
                return false; // found an empty cell
            }
        }
    }
    return true;
}

JNIEXPORT jboolean JNICALL Java_GameJNI_start(JNIEnv *env, jobject jObj) {
    gridSize = 5;

    for (int i = 0; i < gridSize; ++i) {
        for (int j = 0; j < gridSize; ++j) {
            board[i][j] = 0;
        }

    }

    currentPlayer = 1; //  starts
    gameEnded = false;
    winner = 0;

    return JNI_TRUE;
}

JNIEXPORT jobjectArray JNICALL Java_GameJNI_getBoardState(JNIEnv *env, jobject jObj) {

    jclass playerEnumClass = env->FindClass("PlayerEnum");

    // indicates a reference to the PlayerEnum class (L ... ;)
    jfieldID fid_PLAYER1 = env->GetStaticFieldID(playerEnumClass, "PLAYER1", "LPlayerEnum;");
    jfieldID fid_PLAYER2 = env->GetStaticFieldID(playerEnumClass, "PLAYER2", "LPlayerEnum;");
    jfieldID fid_NONE = env->GetStaticFieldID(playerEnumClass, "NONE", "LPlayerEnum;");

    jobject PLAYER1 = env->GetStaticObjectField(playerEnumClass, fid_PLAYER1);
    jobject PLAYER2 = env->GetStaticObjectField(playerEnumClass, fid_PLAYER2);
    jobject NONE = env->GetStaticObjectField(playerEnumClass, fid_NONE);

    // prepare to create array of PlayerEnum
    jclass playerEnumArrayClass = env->FindClass("[LPlayerEnum;");
    jobjectArray outerArray = env->NewObjectArray(gridSize, playerEnumArrayClass, NULL);

    for (int i = 0; i < gridSize; ++i) {
        jobjectArray innerArray = env->NewObjectArray(gridSize, playerEnumClass, NULL);
        for (int j = 0; j < gridSize; ++j) {
            jobject enumValue;
            if (board[i][j] == 1) {
                enumValue = PLAYER1;
            } else if (board[i][j] == 2) {
                enumValue = PLAYER2;
            } else {
                enumValue = NONE;
            }
            env->SetObjectArrayElement(innerArray, j, enumValue);
        }
        env->SetObjectArrayElement(outerArray, i, innerArray);
        env->DeleteLocalRef(innerArray);
    }

    env->DeleteLocalRef(PLAYER1);
    env->DeleteLocalRef(PLAYER2);
    env->DeleteLocalRef(NONE);
    env->DeleteLocalRef(playerEnumArrayClass);

    return outerArray;
}

JNIEXPORT jboolean JNICALL Java_GameJNI_move(JNIEnv *env, jobject jObj, jint row, jint col) {
    if (gameEnded || row < 0 || row >= gridSize || col < 0 || col >= gridSize || board[row][col] != 0) {
        return JNI_FALSE; // Invalid move
    }

    board[row][col] = currentPlayer;

    // Check for a win (3 in a row)
    bool hasWon = false;
    int directions[4][2] = {{0,1}, {1,0}, {1,1}, {1,-1}};

    for (int d = 0; d < 4; ++d) {
        int dx = directions[d][0];
        int dy = directions[d][1];
        int count = 1;

        // Check in the positive direction
        for (int step = 1; step < 3; ++step) {
            int nx = row + dx * step;
            int ny = col + dy * step;
            if (nx >= 0 && ny >= 0 && nx < gridSize && ny < gridSize && board[nx][ny] == currentPlayer) {
                count++;
            } else {
                break;
            }
        }

        // Check in the negative direction
        for (int step = 1; step < 3; ++step) {
            int nx = row - dx * step;
            int ny = col - dy * step;
            if (nx >= 0 && ny >= 0 && nx < gridSize && ny < gridSize && board[nx][ny] == currentPlayer) {
                count++;
            } else {
                break;
            }
        }

        if (count >= 3) {
            hasWon = true;
            break;
        }
    }

    if (hasWon) {
        gameEnded = true;
        winner = currentPlayer;
    } else if (isBoardFull()) {
        gameEnded = true;
        winner = 3;
    } else {
        currentPlayer = (currentPlayer == 1) ? 2 : 1; // Switch player
    }

    return JNI_TRUE;
}

JNIEXPORT jobject JNICALL Java_GameJNI_endWinner(JNIEnv *env, jobject jObj) {

    jclass playerEnumClass = env->FindClass("PlayerEnum");

    jfieldID fid_winner;
    if (winner == 1) {
        fid_winner = env->GetStaticFieldID(playerEnumClass, "PLAYER1", "LPlayerEnum;");
    } else if (winner == 2) {
        fid_winner = env->GetStaticFieldID(playerEnumClass, "PLAYER2", "LPlayerEnum;");
    } else if (winner == 3) {
        fid_winner = env->GetStaticFieldID(playerEnumClass, "DRAW", "LPlayerEnum;");
    } else {
        fid_winner = env->GetStaticFieldID(playerEnumClass, "NONE", "LPlayerEnum;");
    }

    jobject winnerEnum = env->GetStaticObjectField(playerEnumClass, fid_winner);

    env->DeleteLocalRef(playerEnumClass);

    return winnerEnum;
}
